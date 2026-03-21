package com.example.demo.controller.api;

import com.example.demo.dto.CheckoutDto;
import com.example.demo.entity.CartItem;
import com.example.demo.entity.Order;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/checkout")
public class ApiCheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    @Autowired
    private OrderService orderService;

    /**
     * Get checkout information
     * GET /api/checkout
     */
    @GetMapping
    public ResponseEntity<?> getCheckoutInfo() {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            if (cartItems.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Giỏ hàng trống"));
            }

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Lấy thông tin checkout thành công");
            response.put("cartItems", cartItems);
            response.put("cartTotal", cartService.getCartTotal(currentUser));
            response.put("user", Map.of(
                    "id", currentUser.getId(),
                    "fullName", currentUser.getFullName(),
                    "phone", currentUser.getPhone() != null ? currentUser.getPhone() : "",
                    "address", currentUser.getAddress() != null ? currentUser.getAddress() : "",
                    "email", currentUser.getEmail()
            ));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Có lỗi xảy ra: " + e.getMessage()));
        }
    }

    /**
     * Process checkout (create order)
     * POST /api/checkout
     * Request Body: CheckoutDto
     */
    @PostMapping
    public ResponseEntity<?> processCheckout(@Valid @RequestBody CheckoutDto checkoutDto,
                                            BindingResult result) {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            // Validation errors
            if (result.hasErrors()) {
                String errors = result.getAllErrors().stream()
                        .map(error -> error.getDefaultMessage())
                        .collect(Collectors.joining(", "));
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Dữ liệu không hợp lệ: " + errors));
            }

            // Check cart not empty
            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            if (cartItems.isEmpty()) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Giỏ hàng trống"));
            }

            // Create order
            Order order = orderService.createOrder(currentUser, checkoutDto);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Đặt hàng thành công");
            response.put("order", Map.of(
                    "id", order.getId(),
                    "code", order.getCode(),
                    "status", order.getStatus(),
                    "totalAmount", order.getTotalAmount(),
                    "customerName", order.getCustomerName(),
                    "customerPhone", order.getCustomerPhone(),
                    "customerAddress", order.getCustomerAddress(),
                    "paymentMethod", order.getPaymentMethod(),
                    "note", order.getNote() != null ? order.getNote() : ""
            ));

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Không thể đặt hàng: " + e.getMessage()));
        }
    }

    // Helper method to create error response
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        return response;
    }
}
