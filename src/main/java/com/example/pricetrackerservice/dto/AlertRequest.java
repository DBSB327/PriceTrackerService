package com.example.pricetrackerservice.dto;

import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.Direction;
import com.example.pricetrackerservice.enums.PriceSource;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class AlertRequest {

    @NotNull
    private AssetSymbol assetSymbol;

    @NotNull
    private BigDecimal price;

    @NotNull
    private Direction direction;

    @NotNull
    private PriceSource priceSource;
}
