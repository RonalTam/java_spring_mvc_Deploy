package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listUsers(Model model) {
        model.addAttribute("users", userService.findAll());
        model.addAttribute("pageTitle", "Người dùng");
        return "users/list";
    }

    @GetMapping("/new")
    public String newUserForm(Model model) {
        model.addAttribute("user", new User());
        model.addAttribute("pageTitle", "Thêm người dùng");
        return "users/form";
    }

    @PostMapping
    public String saveUser(@ModelAttribute User user, RedirectAttributes redirect) {
        userService.save(user);
        redirect.addFlashAttribute("message", "Lưu người dùng thành công!");
        return "redirect:/users";
    }

    @GetMapping("/{id}/edit")
    public String editUserForm(@PathVariable Integer id, Model model) {
        User user = userService.findById(id);
        if (user == null) {
            return "redirect:/users";
        }
        model.addAttribute("user", user);
        model.addAttribute("pageTitle", "Sửa người dùng");
        return "users/form";
    }

    @GetMapping("/{id}/delete")
    public String deleteUser(@PathVariable Integer id, RedirectAttributes redirect) {
        userService.delete(id);
        redirect.addFlashAttribute("message", "Đã xóa người dùng!");
        return "redirect:/users";
    }
}
