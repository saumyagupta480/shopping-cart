package com.ecart.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ProductTest {
    @Test
    void shouldAcceptZeroPrice() {
        Product product = new Product("zero-price", BigDecimal.ZERO);

        assertEquals(BigDecimal.ZERO, product.price());
    }

    @Test
    void shouldAcceptPositivePrice() {
        Product product = new Product("cornflakes", new BigDecimal("2.50"));

        assertEquals(new BigDecimal("2.50"), product.price());
    }

    @Test
    void shouldThrowExceptionNullPrice() {
        assertThrows(IllegalArgumentException.class, () -> new Product("invalid", null));
    }

    @Test
    void shouldThrowExceptionNegativePrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("invalid", new BigDecimal("-0.01")));
    }
}
