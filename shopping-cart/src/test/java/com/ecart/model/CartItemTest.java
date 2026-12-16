package com.ecart.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CartItemTest {
    @Test
    void shouldAddQuantityOfProduct() {
        CartItem item = new CartItem("cornflakes", 2, new BigDecimal("3.25"));

        item.addQuantity(3);

        assertEquals(5, item.quantity());
    }

    @Test
    void shouldCalculateTotalForCartItem() {
        CartItem item = new CartItem("cornflakes", 2, new BigDecimal("3.25"));

        assertEquals(new BigDecimal("6.50"), item.getTotalPrice());
    }

    @Test
    void shouldCalculateZeroAsTotalForNoQuantity() {
        CartItem item = new CartItem("cornflakes", 0, new BigDecimal("3.25"));

        assertEquals(new BigDecimal("0.00"), item.getTotalPrice());
    }
}
