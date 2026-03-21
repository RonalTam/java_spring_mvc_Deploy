package com.example.demo.controller;

import com.example.demo.entity.Order;
import com.example.demo.service.OrderService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserService userService;

    @GetMapping
    public String listOrders(Model model) {
        model.addAttribute("orders", orderService.findAll());
        model.addAttribute("pageTitle", "Đơn hàng");
        return "orders/list";
    }

    @GetMapping("/new")
    public String newOrderForm(Model model) {
        model.addAttribute("order", new Order());
        model.addAttribute("users", userService.findAll());
        model.addAttribute("pageTitle", "Tạo đơn hàng");
        return "orders/form";
    }

    @PostMapping
    public String saveOrder(@ModelAttribute Order order, RedirectAttributes redirect) {
        orderService.save(order);
        redirect.addFlashAttribute("message", "Lưu đơn hàng thành công!");
        return "redirect:/orders";
    }

    @GetMapping("/{id}/edit")
    public String editOrderForm(@PathVariable Integer id, Model model) {
        Order order = orderService.findById(id);
        if (order == null) {
            return "redirect:/orders";
        }
        model.addAttribute("order", order);
        model.addAttribute("users", userService.findAll());
        model.addAttribute("pageTitle", "Sửa đơn hàng");
        return "orders/form";
    }

    @GetMapping("/{id}/delete")
    public String deleteOrder(@PathVariable Integer id, RedirectAttributes redirect) {
        orderService.delete(id);
        redirect.addFlashAttribute("message", "Đã xóa đơn hàng!");
        return "redirect:/orders";
    }
}
