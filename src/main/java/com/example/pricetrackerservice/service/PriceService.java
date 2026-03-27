package com.example.pricetrackerservice.service;


import com.example.pricetrackerservice.client.impl.BinanceApiClient;
import com.example.pricetrackerservice.client.impl.CoinGeckoApiClient;
import com.example.pricetrackerservice.dto.PriceResponse;
import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.PriceSource;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Slf4j
@Service
@RequiredArgsConstructor
public class PriceService {

    private final BinanceApiClient binanceApiClient;
    private final CoinGeckoApiClient coinGeckoApiClient;

    public PriceResponse getCurrentPrices(AssetSymbol assetSymbol, PriceSource priceSource) {
        log.info("Fetching price for {} from {}", assetSymbol, priceSource);

        BigDecimal price;

        switch (priceSource) {
            case BINANCE -> price = binanceApiClient.getPrice(assetSymbol.getBinanceSymbol());
            case COINGECKO -> price = coinGeckoApiClient.getPrice(assetSymbol.getCoinGeckoId());
            default -> throw new IllegalArgumentException("Invalid price source");
        }

        return new PriceResponse(price, priceSource.name());

    }
}
