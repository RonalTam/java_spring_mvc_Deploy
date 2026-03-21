package com.example.demo.controller;

import com.example.demo.dto.CheckoutDto;
import com.example.demo.entity.CartItem;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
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
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String viewCart(Model model) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        List<CartItem> cartItems = cartService.getCartItems(currentUser);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", cartService.getCartTotal(currentUser));
        return "shop/cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Integer productId,
                           @RequestParam(defaultValue = "1") Integer quantity,
                           RedirectAttributes redirectAttributes) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        try {
            cartService.addToCart(currentUser, productId, quantity);
            redirectAttributes.addFlashAttribute("success", "Đã thêm sản phẩm vào giỏ hàng");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể thêm sản phẩm vào giỏ hàng");
        }

        return "redirect:/cart";
    }

    @PostMapping("/update/{id}")
    public String updateCartItem(@PathVariable Integer id,
                                @RequestParam Integer quantity,
                                RedirectAttributes redirectAttributes) {
        try {
            cartService.updateCartItem(id, quantity);
            redirectAttributes.addFlashAttribute("success", "Đã cập nhật giỏ hàng");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể cập nhật giỏ hàng");
        }
        return "redirect:/cart";
    }

    @PostMapping("/remove/{id}")
    public String removeFromCart(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            cartService.removeFromCart(id);
            redirectAttributes.addFlashAttribute("success", "Đã xóa sản phẩm khỏi giỏ hàng");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Không thể xóa sản phẩm");
        }
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String showCheckoutForm(Model model) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        List<CartItem> cartItems = cartService.getCartItems(currentUser);
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }

        CheckoutDto checkoutDto = new CheckoutDto();
        checkoutDto.setCustomerName(currentUser.getFullName());
        checkoutDto.setCustomerPhone(currentUser.getPhone());
        checkoutDto.setCustomerAddress(currentUser.getAddress());

        model.addAttribute("checkout", checkoutDto);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", cartService.getCartTotal(currentUser));
        return "shop/checkout";
    }

    @PostMapping("/checkout")
    public String processCheckout(@Valid @ModelAttribute("checkout") CheckoutDto checkoutDto,
                                  BindingResult result,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        User currentUser = userService.getCurrentUser();
        if (currentUser == null) {
            return "redirect:/login";
        }

        if (result.hasErrors()) {
            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            model.addAttribute("cartItems", cartItems);
            model.addAttribute("cartTotal", cartService.getCartTotal(currentUser));
            return "shop/checkout";
        }

        try {
            orderService.createOrder(currentUser, checkoutDto);
            redirectAttributes.addFlashAttribute("success", "Đặt hàng thành công!");
            return "redirect:/shop/order-success";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Có lỗi xảy ra: " + e.getMessage());
            return "redirect:/cart/checkout";
        }
    }
}
