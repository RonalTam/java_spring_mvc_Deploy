package com.example.demo.controller;

import com.example.demo.entity.Category;
import com.example.demo.entity.Order;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.service.CategoryService;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/shop")
public class ShopController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String shopHome(Model model) {
        List<Category> categories = categoryService.findAll();
        List<Product> products = productService.getAllProducts();

        model.addAttribute("categories", categories);
        model.addAttribute("products", products);
        model.addAttribute("pageTitle", "Cửa hàng");
        return "shop/index";
    }

    @GetMapping("/products")
    public String products(Model model,
                          @RequestParam(required = false) Integer categoryId,
                          @RequestParam(required = false) String keyword,
                          @RequestParam(defaultValue = "0") int page) {

        int pageSize = 12;
        Page<Product> productPage;

        if (keyword != null && !keyword.isEmpty()) {
            productPage = productService.searchProducts(keyword, PageRequest.of(page, pageSize));
        } else if (categoryId != null) {
            productPage = productService.getProductsByCategory(categoryId, PageRequest.of(page, pageSize));
        } else {
            productPage = productService.getProductsPage(PageRequest.of(page, pageSize));
        }

        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("products", productPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productPage.getTotalPages());
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("keyword", keyword);
        model.addAttribute("pageTitle", "Sản phẩm");
        return "shop/products";
    }

    @GetMapping("/product/{id}")
    public String productDetail(@PathVariable Integer id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/shop";
        }

        // Increment view count
        product.setView(product.getView() + 1);
        productService.saveProduct(product);

        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("pageTitle", product.getName());
        return "shop/product-detail";
    }

    @GetMapping("/order-success")
    public String orderSuccess(Model model) {
        model.addAttribute("pageTitle", "Đặt hàng thành công");
        return "shop/order-success";
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", currentUser);
        model.addAttribute("pageTitle", "Thông tin cá nhân");
        return "shop/profile";
    }

    @GetMapping("/orders")
    public String myOrders(Model model) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        List<Order> orders = orderService.findByUser(currentUser);
        model.addAttribute("orders", orders);
        model.addAttribute("pageTitle", "Đơn hàng của tôi");
        return "shop/orders";
    }
}

