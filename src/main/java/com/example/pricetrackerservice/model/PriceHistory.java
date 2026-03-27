package com.example.pricetrackerservice.model;

import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.PriceSource;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "price_history")
public class PriceHistory {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssetSymbol assetSymbol;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PriceSource priceSource;

    @Column(nullable = false)
    private LocalDateTime timestamp;
}
