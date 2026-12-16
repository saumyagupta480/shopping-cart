package com.ecart.model;

import java.math.BigDecimal;

public class CartItem {
    private final String productName;
    private int quantity;
    private final BigDecimal price;

    public CartItem(String productName, int quantity, BigDecimal price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public String productName() {
        return productName;
    }

    public int quantity() {
        return quantity;
    }

    public BigDecimal price() {
        return price;
    }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    public BigDecimal getTotalPrice(){
        return BigDecimal.valueOf(quantity).multiply(price);
    }
}
