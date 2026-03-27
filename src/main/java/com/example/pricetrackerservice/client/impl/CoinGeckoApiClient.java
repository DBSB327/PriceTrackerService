package com.example.pricetrackerservice.client.impl;

import com.example.pricetrackerservice.client.CryptoPriceClient;
import com.example.pricetrackerservice.exception.CryptoApiException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class CoinGeckoApiClient implements CryptoPriceClient {

    private final RestTemplate restTemplate;

    @Value("${api.coingecko.base-url}")
    private String baseUrl;

    @Override
    public BigDecimal getPrice(String coinId) {

        String url = String.format("%s/simple/price?ids=%s&vs_currencies=usd", baseUrl, coinId);

        Map<String, Map<String, Double>> response = restTemplate.getForObject(url, Map.class);

        if(response == null || !response.containsKey(coinId)) {
            log.error("Invalid response from CoinGecko for coin: {}", coinId);
            throw new CryptoApiException("CoinGecko response invalid");
        }

        Double price = response.get(coinId).get("usd");

        return BigDecimal.valueOf(price);
    }
}
