package com.example.pricetrackerservice.dto;

import lombok.Data;

import java.util.Map;

@Data
public class CoinGeckoResponse {
    private Map<String, Map<String, String>> price;
}
