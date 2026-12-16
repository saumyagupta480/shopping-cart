package com.ecart;

import com.ecart.service.ShoppingCart;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addToCart("cornflakes", 1);
        cart.addToCart("cornflakes", 1);  // Quantity aggregates to 2
        cart.addToCart("weetabix", 1);

        // Get cart state
        BigDecimal subtotal = cart.getSubTotal();
        BigDecimal tax = cart.getTaxPayable();
        BigDecimal total = cart.getTotalPayable();

        System.out.println("subtotal " + subtotal);      // 15.02
        System.out.println("tax " + tax);                // 1.88
        System.out.println("total " + total);            // 16.90

    }
}
