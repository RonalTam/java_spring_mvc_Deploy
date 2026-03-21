package com.example.demo.controller.api;

import com.example.demo.dto.OrderDto;
import com.example.demo.entity.Order;
import com.example.demo.mapper.OrderMapper;
import com.example.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class ApiOrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderMapper orderMapper;

    // 1. Lấy danh sách tất cả orders (GET)
    @GetMapping
    public ResponseEntity<List<OrderDto>> getAll() {
        try {
            List<Order> orders = orderService.findAllOrders();
            List<OrderDto> orderDtos = orderMapper.toDtoList(orders);
            return new ResponseEntity<>(orderDtos, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 2. Lấy chi tiết 1 order theo ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> findById(@PathVariable Integer id) {
        try {
            Order order = orderService.findById(id);
            if (order != null) {
                OrderDto orderDto = orderMapper.toDto(order);
                return new ResponseEntity<>(orderDto, HttpStatus.OK);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 3. Cập nhật trạng thái order (PUT)
    @PutMapping("/{id}/status")
    public ResponseEntity<OrderDto> updateStatus(@PathVariable Integer id, @RequestBody Map<String, String> request) {
        try {
            Order existingOrder = orderService.findById(id);
            if (existingOrder != null) {
                String newStatus = request.get("status");
                if (newStatus != null && !newStatus.isEmpty()) {
                    existingOrder.setStatus(newStatus);
                    Order updatedOrder = orderService.save(existingOrder);
                    OrderDto orderDto = orderMapper.toDto(updatedOrder);
                    return new ResponseEntity<>(orderDto, HttpStatus.OK);
                }
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 4. Xóa order (DELETE)
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Integer id) {
        try {
            Order order = orderService.findById(id);
            if (order != null) {
                orderService.delete(id);
                return ResponseEntity.ok(Map.of("message", "Đã xóa đơn hàng thành công"));
            }
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
