package com.example.pricetrackerservice.client;

import java.math.BigDecimal;

public interface CryptoPriceClient {
    BigDecimal getPrice(String symbol);
}
