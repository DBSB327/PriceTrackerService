package com.example.pricetrackerservice.dto;

import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.PriceSource;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PriceHistoryResponse {
    private AssetSymbol assetSymbol;
    private BigDecimal price;
    private LocalDateTime timestamp;
    private PriceSource priceSource;
}
