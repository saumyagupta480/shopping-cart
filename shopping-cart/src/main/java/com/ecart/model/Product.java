package com.ecart.model;

import java.math.BigDecimal;

public record Product(String title, BigDecimal price) {
    public Product{
        if(price==null || price.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Price cannot be null or negative");
        }
    }
}
