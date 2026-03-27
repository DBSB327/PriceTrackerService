package com.example.pricetrackerservice.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class BinancePriceResponse {
    private String symbol;
    private String price;
}
