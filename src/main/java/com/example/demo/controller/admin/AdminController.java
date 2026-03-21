package com.example.demo.controller.admin;

import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.service.CategoryService;
import com.example.demo.service.OrderService;
import com.example.demo.service.ProductService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private ProductService productService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("pageTitle", "Quản trị");
        model.addAttribute("totalProducts", productService.getAllProducts().size());
        model.addAttribute("totalCategories", categoryService.findAll().size());
        model.addAttribute("totalUsers", userService.findAll().size());
        model.addAttribute("totalOrders", orderService.findAll().size());
        return "admin/dashboard";
    }

    // Product Management
    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        model.addAttribute("pageTitle", "Quản lý sản phẩm");
        return "admin/products/list";
    }

    @GetMapping("/products/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("pageTitle", "Thêm sản phẩm");
        return "admin/products/form";
    }

    @GetMapping("/products/edit/{id}")
    public String showEditProductForm(@PathVariable Integer id, Model model) {
        Product product = productService.getProductById(id);
        if (product == null) {
            return "redirect:/admin/products";
        }
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("pageTitle", "Sửa sản phẩm");
        return "admin/products/form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@Valid @ModelAttribute("product") Product product,
                             BindingResult result,
                             Model model,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("categories", categoryService.findAll());
            return "admin/products/form";
        }

        try {
            productService.saveProduct(product);
            redirectAttributes.addFlashAttribute("success", "Lưu sản phẩm thành công");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/products";
    }

    @PostMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            productService.deleteProduct(id);
            redirectAttributes.addFlashAttribute("success", "Xóa sản phẩm thành công");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/products";
    }

    // Category Management
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("pageTitle", "Quản lý danh mục");
        return "admin/categories/list";
    }

    @GetMapping("/categories/add")
    public String showAddCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        model.addAttribute("pageTitle", "Thêm danh mục");
        return "admin/categories/form";
    }

    @GetMapping("/categories/edit/{id}")
    public String showEditCategoryForm(@PathVariable Integer id, Model model) {
        Category category = categoryService.findById(id);
        if (category == null) {
            return "redirect:/admin/categories";
        }
        model.addAttribute("category", category);
        model.addAttribute("pageTitle", "Sửa danh mục");
        return "admin/categories/form";
    }

    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute("category") Category category,
                              RedirectAttributes redirectAttributes) {
        try {
            categoryService.save(category);
            redirectAttributes.addFlashAttribute("success", "Lưu danh mục thành công");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/categories";
    }

    @PostMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            categoryService.delete(id);
            redirectAttributes.addFlashAttribute("success", "Xóa danh mục thành công");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/categories";
    }

    // User Management
    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("pageTitle", "Quản lý người dùng");
        return "admin/users/list";
    }

    @GetMapping("/users/edit/{id}")
    public String showEditUserForm(@PathVariable Integer id, Model model) {
        var user = userService.findById(id);
        if (user == null) {
            return "redirect:/admin/users";
        }
        model.addAttribute("user", user);
        model.addAttribute("pageTitle", "Sửa người dùng");
        return "admin/users/form";
    }

    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute("user") User user,
                          @RequestParam(required = false) String newPassword,
                          RedirectAttributes redirectAttributes) {
        try {
            var existingUser = userService.findById(user.getId());
            if (existingUser != null) {
                existingUser.setFullName(user.getFullName());
                existingUser.setPhone(user.getPhone());
                existingUser.setAddress(user.getAddress());
                existingUser.setRole(user.getRole());
                existingUser.setEnabled(user.getEnabled());

                // Only update password if provided
                if (newPassword != null && !newPassword.isEmpty()) {
                    existingUser.setPassword(userService.encodePassword(newPassword));
                }

                userService.save(existingUser);
                redirectAttributes.addFlashAttribute("success", "Cập nhật người dùng thành công");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    @PostMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            var user = userService.findById(id);
            if (user != null && !user.getRole().equals("ROLE_ADMIN")) {
                userService.delete(id);
                redirectAttributes.addFlashAttribute("success", "Xóa người dùng thành công");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không thể xóa tài khoản Admin");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    @PostMapping("/users/toggle-status/{id}")
    public String toggleUserStatus(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            var user = userService.findById(id);
            if (user != null && !user.getRole().equals("ROLE_ADMIN")) {
                user.setEnabled(!user.getEnabled());
                userService.save(user);
                String status = user.getEnabled() ? "kích hoạt" : "vô hiệu hóa";
                redirectAttributes.addFlashAttribute("success", "Đã " + status + " tài khoản thành công");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không thể thay đổi trạng thái tài khoản Admin");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/users";
    }

    // Order Management
    @GetMapping("/orders")
    public String listOrders(@RequestParam(required = false) String status,
                            @RequestParam(required = false) String keyword,
                            Model model) {
        java.util.List<com.example.demo.entity.Order> orders;

        if (status != null && !status.isEmpty()) {
            // Filter by status
            orders = orderService.findAllOrders().stream()
                .filter(o -> o.getStatus().equals(status))
                .toList();
        } else if (keyword != null && !keyword.isEmpty()) {
            // Search by customer name or order code
            orders = orderService.findAllOrders().stream()
                .filter(o -> o.getCustomerName().toLowerCase().contains(keyword.toLowerCase()) ||
                           (o.getCode() != null && o.getCode().toLowerCase().contains(keyword.toLowerCase())))
                .toList();
        } else {
            orders = orderService.findAllOrders();
        }

        model.addAttribute("orders", orders);
        model.addAttribute("pageTitle", "Quản lý đơn hàng");
        model.addAttribute("selectedStatus", status);
        model.addAttribute("keyword", keyword);
        return "admin/orders/list";
    }

    @GetMapping("/orders/{id}")
    public String viewOrder(@PathVariable Integer id, Model model) {
        var order = orderService.findById(id);
        if (order == null) {
            return "redirect:/admin/orders";
        }
        model.addAttribute("order", order);
        model.addAttribute("pageTitle", "Chi tiết đơn hàng #" + id);
        return "admin/orders/detail";
    }

    @PostMapping("/orders/update-status/{id}")
    public String updateOrderStatus(@PathVariable Integer id,
                                   @RequestParam String status,
                                   RedirectAttributes redirectAttributes) {
        try {
            var order = orderService.findById(id);
            if (order != null) {
                order.setStatus(status);
                orderService.save(order);
                redirectAttributes.addFlashAttribute("success", "Cập nhật trạng thái thành công");
            } else {
                redirectAttributes.addFlashAttribute("error", "Không tìm thấy đơn hàng");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/orders";
    }

    @PostMapping("/orders/delete/{id}")
    public String deleteOrder(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            var order = orderService.findById(id);
            if (order != null && order.getStatus().equals("CANCELLED")) {
                orderService.delete(id);
                redirectAttributes.addFlashAttribute("success", "Xóa đơn hàng thành công");
            } else {
                redirectAttributes.addFlashAttribute("error", "Chỉ có thể xóa đơn hàng đã hủy");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Lỗi: " + e.getMessage());
        }
        return "redirect:/admin/orders";
    }

    @GetMapping("/orders/print/{id}")
    public String printOrder(@PathVariable Integer id, Model model) {
        var order = orderService.findById(id);
        if (order == null) {
            return "redirect:/admin/orders";
        }
        model.addAttribute("order", order);
        model.addAttribute("pageTitle", "In hóa đơn #" + id);
        return "admin/orders/print";
    }
}
