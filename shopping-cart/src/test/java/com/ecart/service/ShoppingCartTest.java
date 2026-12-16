package com.ecart.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShoppingCartTest {
    @Test
    void shouldAddProductSuccessfully() {
        ShoppingCart cart = new ShoppingCart();

        cart.addToCart("cornflakes", 2);

        assertEquals(new BigDecimal("5.04"), cart.getSubTotal());
    }

    @Test
    void shouldCreateEmptyCartByDefault() {
        ShoppingCart cart = new ShoppingCart();

        assertEquals(new BigDecimal("0.00"), cart.getSubTotal());
    }

    @Test
    void shouldStartWithZeroAmounts() {
        ShoppingCart cart = new ShoppingCart();

        assertEquals(new BigDecimal("0.00"), cart.getSubTotal());
        assertEquals(new BigDecimal("0.00"), cart.getTaxPayable());
        assertEquals(new BigDecimal("0.00"), cart.getTotalPayable());
    }

    @Test
    void shouldThrowExceptionForNullProductName() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addToCart(null, 1));
    }

    @Test
    void shouldThrowExceptionForEmptyProductName() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addToCart("", 1));
    }

    @Test
    void shouldThrowExceptionForBlankProductName() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addToCart("  ", 1));
    }

    @Test
    void shouldThrowExceptionForZeroQuantity() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addToCart("cornflakes", 0));
    }

    @Test
    void shouldThrowExceptionForNegativeQuantity() {
        ShoppingCart cart = new ShoppingCart();

        assertThrows(IllegalArgumentException.class, () -> cart.addToCart("cornflakes", -1));
    }
}
