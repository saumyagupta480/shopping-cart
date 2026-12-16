package com.ecart.client;

import java.math.BigDecimal;

public interface PriceClient {
    BigDecimal getPrice(String productName);
}
