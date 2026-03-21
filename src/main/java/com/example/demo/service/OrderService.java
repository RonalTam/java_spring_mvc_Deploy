package com.example.demo.service;

import com.example.demo.dto.CheckoutDto;
import com.example.demo.entity.Order;
import com.example.demo.entity.User;

import java.util.List;

public interface OrderService {
    List<Order> findAll();
    Order findById(Integer id);
    Order save(Order order);
    void delete(Integer id);
    Order createOrder(User user, CheckoutDto checkoutDto);
    List<Order> findByUser(User user);
    List<Order> findAllOrders();
}
