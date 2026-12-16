package com.ecart.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class PricingExceptionsTest {
    @Test
    void shouldCreatePriceApiExceptionWithMessage() {
        PriceApiException exception = new PriceApiException("price API failure");

        assertEquals("price API failure", exception.getMessage());
    }

    @Test
    void shouldCreatePriceApiExceptionWithMessageAndCause() {
        RuntimeException cause = new RuntimeException("network");
        PriceApiException exception = new PriceApiException("network failure", cause);

        assertEquals("network failure", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    void shouldCreatePriceNotFoundExceptionWithMessage() {
        PriceNotFoundException exception = new PriceNotFoundException("price not found");

        assertEquals("price not found", exception.getMessage());
    }
}
