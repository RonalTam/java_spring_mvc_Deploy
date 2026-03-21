package com.example.demo.controller;

import com.example.demo.entity.Product;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @GetMapping("/")
    public String index(Model model) {
        List<Product> featuredProducts = productService.getFeaturedProducts();

        model.addAttribute("pageTitle", "Trang chủ - Cửa hàng điện tử");
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("featuredProducts", featuredProducts);
        return "index";
    }
}
