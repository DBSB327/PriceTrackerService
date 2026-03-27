package com.example.pricetrackerservice.client.impl;

import com.example.pricetrackerservice.client.CryptoPriceClient;
import com.example.pricetrackerservice.dto.BinancePriceResponse;
import com.example.pricetrackerservice.exception.CryptoApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class BinanceApiClient implements CryptoPriceClient {

    private final RestTemplate restTemplate;
    @Value("${api.binance.base-url}")
    private String baseUrl;

    @Override
    public BigDecimal getPrice(String symbol) {
        String url = String.format("%s/api/v3/ticker/price?symbol=%s", baseUrl, symbol);

        BinancePriceResponse response = restTemplate.getForObject(url, BinancePriceResponse.class);

        if(response == null || response.getPrice() == null) {
            log.error("Binance returned empty response for symbol: {}", symbol);
                throw new CryptoApiException("Binance returned empty response");
        }
        return new BigDecimal(response.getPrice());
    }
}
