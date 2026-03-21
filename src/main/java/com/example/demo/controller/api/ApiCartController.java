package com.example.demo.controller.api;

import com.example.demo.entity.CartItem;
import com.example.demo.entity.User;
import com.example.demo.service.CartService;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
public class ApiCartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private UserService userService;

    /**
     * Get cart items
     * GET /api/cart
     */
    @GetMapping
    public ResponseEntity<?> getCart() {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            BigDecimal cartTotal = cartService.getCartTotal(currentUser);
            int itemCount = cartItems.stream().mapToInt(CartItem::getQuantity).sum();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Lấy giỏ hàng thành công");
            response.put("cartItems", cartItems);
            response.put("cartTotal", cartTotal);
            response.put("itemCount", itemCount);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Có lỗi xảy ra: " + e.getMessage()));
        }
    }

    /**
     * Add product to cart
     * POST /api/cart/add
     * Request Body: { "productId": 1, "quantity": 1 }
     */
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Integer> request) {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            Integer productId = request.get("productId");
            Integer quantity = request.getOrDefault("quantity", 1);

            if (productId == null) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Thiếu thông tin productId"));
            }

            cartService.addToCart(currentUser, productId, quantity);

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            BigDecimal cartTotal = cartService.getCartTotal(currentUser);
            int itemCount = cartItems.stream().mapToInt(CartItem::getQuantity).sum();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Đã thêm sản phẩm vào giỏ hàng");
            response.put("cartItems", cartItems);
            response.put("cartTotal", cartTotal);
            response.put("itemCount", itemCount);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Không thể thêm sản phẩm vào giỏ hàng: " + e.getMessage()));
        }
    }

    /**
     * Update cart item quantity
     * PUT /api/cart/update/{id}
     * Request Body: { "quantity": 3 }
     */
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateCartItem(@PathVariable Integer id, @RequestBody Map<String, Integer> request) {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            Integer quantity = request.get("quantity");
            if (quantity == null) {
                return ResponseEntity.badRequest()
                        .body(createErrorResponse("Thiếu thông tin quantity"));
            }

            cartService.updateCartItem(id, quantity);

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            BigDecimal cartTotal = cartService.getCartTotal(currentUser);
            int itemCount = cartItems.stream().mapToInt(CartItem::getQuantity).sum();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Đã cập nhật giỏ hàng");
            response.put("cartItems", cartItems);
            response.put("cartTotal", cartTotal);
            response.put("itemCount", itemCount);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Không thể cập nhật giỏ hàng: " + e.getMessage()));
        }
    }

    /**
     * Remove item from cart
     * DELETE /api/cart/remove/{id}
     */
    @DeleteMapping("/remove/{id}")
    public ResponseEntity<?> removeFromCart(@PathVariable Integer id) {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            cartService.removeFromCart(id);

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            BigDecimal cartTotal = cartService.getCartTotal(currentUser);
            int itemCount = cartItems.stream().mapToInt(CartItem::getQuantity).sum();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Đã xóa sản phẩm khỏi giỏ hàng");
            response.put("cartItems", cartItems);
            response.put("cartTotal", cartTotal);
            response.put("itemCount", itemCount);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Không thể xóa sản phẩm: " + e.getMessage()));
        }
    }

    /**
     * Clear all cart items
     * DELETE /api/cart/clear
     */
    @DeleteMapping("/clear")
    public ResponseEntity<?> clearCart() {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            for (CartItem item : cartItems) {
                cartService.removeFromCart(item.getId());
            }

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Đã xóa toàn bộ giỏ hàng");
            response.put("cartItems", List.of());
            response.put("cartTotal", BigDecimal.ZERO);
            response.put("itemCount", 0);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Không thể xóa giỏ hàng: " + e.getMessage()));
        }
    }

    /**
     * Get cart count (số lượng items trong giỏ)
     * GET /api/cart/count
     */
    @GetMapping("/count")
    public ResponseEntity<?> getCartCount() {
        try {
            User currentUser = userService.getCurrentUser();
            if (currentUser == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(createErrorResponse("Chưa đăng nhập"));
            }

            List<CartItem> cartItems = cartService.getCartItems(currentUser);
            int count = cartItems.stream()
                    .mapToInt(CartItem::getQuantity)
                    .sum();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("count", count);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Có lỗi xảy ra: " + e.getMessage()));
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
