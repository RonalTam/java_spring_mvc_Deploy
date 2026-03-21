package com.example.demo.dto;

import com.example.demo.entity.CartItem;

import java.math.BigDecimal;
import java.util.List;

public class CartResponse {
    private boolean success;
    private String message;
    private List<CartItem> cartItems;
    private BigDecimal cartTotal;
    private int itemCount;

    public CartResponse() {
    }

    public CartResponse(boolean success, String message, List<CartItem> cartItems, BigDecimal cartTotal) {
        this.success = success;
        this.message = message;
        this.cartItems = cartItems;
        this.cartTotal = cartTotal;
        this.itemCount = cartItems != null ? cartItems.stream().mapToInt(CartItem::getQuantity).sum() : 0;
    }

    public CartResponse(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void setCartItems(List<CartItem> cartItems) {
        this.cartItems = cartItems;
        this.itemCount = cartItems != null ? cartItems.stream().mapToInt(CartItem::getQuantity).sum() : 0;
    }

    public BigDecimal getCartTotal() {
        return cartTotal;
    }

    public void setCartTotal(BigDecimal cartTotal) {
        this.cartTotal = cartTotal;
    }

    public int getItemCount() {
        return itemCount;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }
}
