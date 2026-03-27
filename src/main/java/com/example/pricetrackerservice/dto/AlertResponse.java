package com.example.pricetrackerservice.dto;

import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.Direction;
import com.example.pricetrackerservice.enums.PriceSource;
import com.example.pricetrackerservice.enums.Status;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class AlertResponse {
    private Long id;
    private AssetSymbol assetSymbol;
    private Direction direction;
    private BigDecimal price;
    private PriceSource priceSource;
    private Status status;
}
