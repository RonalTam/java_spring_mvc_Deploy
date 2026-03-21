package com.example.demo.controller.api;

import com.example.demo.entity.OrderItem;
import com.example.demo.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class ApiOrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // 1. Lấy danh sách tất cả order items (GET)
    @GetMapping
    public ResponseEntity<List<OrderItem>> getAll() {
        return new ResponseEntity<>(orderItemService.findAll(), HttpStatus.OK);
    }

    // 2. Lấy chi tiết 1 order item theo ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> findById(@PathVariable Integer id) {
        OrderItem orderItem = orderItemService.findById(id);
        return orderItem != null
                ? new ResponseEntity<>(orderItem, HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 3. Tạo mới order item (POST)
    @PostMapping
    public ResponseEntity<Void> create(@RequestBody OrderItem orderItem) {
        orderItemService.save(orderItem);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    // 4. Cập nhật order item (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> update(@PathVariable Integer id, @RequestBody OrderItem orderItem) {
        OrderItem existingOrderItem = orderItemService.findById(id);
        if (existingOrderItem != null) {
            orderItem.setId(id);
            orderItemService.save(orderItem);
            return new ResponseEntity<>(orderItem, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 5. Xóa order item (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        orderItemService.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
