package com.ecart.service;

import com.ecart.client.EEPriceClient;
import com.ecart.client.PriceClient;
import com.ecart.model.CartItem;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private static final int ROUND_SCALE = 2;
    public static final BigDecimal TAX_RATE = new BigDecimal("0.125");
    private final PriceClient priceClient;
    private final Map<String, CartItem> cartItems;


    public ShoppingCart() {
        this.priceClient = new EEPriceClient();
        this.cartItems = new HashMap<>();
    }

    public void addToCart(String productName, int quantity) {
        validateProduct(productName, quantity);

        CartItem existingCartItem = cartItems.get(productName);
        if (existingCartItem == null) {
            BigDecimal price = roundAmount(priceClient.getPrice(productName));
            cartItems.put(productName, new CartItem(productName, quantity, price));
        } else {
            existingCartItem.addQuantity(quantity);
        }
    }

    private void validateProduct(String productName, int quantity) {
        if (productName == null || productName.isBlank())
            throw new IllegalArgumentException("Product name cannot be null or empty");

        if (quantity <= 0)
            throw new IllegalArgumentException("Quantity should be greater than zero");
    }

    public BigDecimal getSubTotal() {
        BigDecimal subtotal = cartItems.values().stream().map(CartItem::getTotalPrice)
                .reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
        return roundAmount(subtotal);
    }

    public BigDecimal getTaxPayable() {
        return roundAmount(getSubTotal().multiply(TAX_RATE));
    }

    public BigDecimal getTotalPayable() {
        BigDecimal subtotal = getSubTotal();
        return roundAmount(subtotal.add(subtotal.multiply(TAX_RATE)));
    }

    private static BigDecimal roundAmount(BigDecimal amount) {
        return amount.setScale(ROUND_SCALE, RoundingMode.HALF_UP);
    }
}
