package com.example.demo.service;

import com.example.demo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getProductById(Integer id);
    Product saveProduct(Product product);
    void deleteProduct(Integer id);
    void deleteAll();
    Page<Product> getProductsPage(Pageable pageable);
    Page<Product> getProductsByCategory(Integer categoryId, Pageable pageable);
    Page<Product> searchProducts(String keyword, Pageable pageable);
    List<Product> getFeaturedProducts();
}
