package com.example.pricetrackerservice.service;

import com.example.pricetrackerservice.dto.PriceHistoryResponse;
import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.PriceSource;
import com.example.pricetrackerservice.mapper.PriceHistoryMapper;
import com.example.pricetrackerservice.model.PriceHistory;
import com.example.pricetrackerservice.repository.PriceHistoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class PriceHistoryService {

    private final PriceHistoryRepository priceHistoryRepository;
    private final PriceHistoryMapper priceHistoryMapper;

    @Transactional
    public void logPrice(AssetSymbol assetSymbol, BigDecimal price, PriceSource priceSource) {
        log.info("Recording price: {} = {} ({})", assetSymbol, price, priceSource);

        PriceHistory priceHistory = new PriceHistory();
        priceHistory.setAssetSymbol(assetSymbol);
        priceHistory.setPrice(price);
        priceHistory.setPriceSource(priceSource);
        priceHistory.setTimestamp(LocalDateTime.now());

        priceHistoryRepository.save(priceHistory);
    }

    @Transactional(readOnly = true)
    public Page<PriceHistoryResponse> getHistory(AssetSymbol assetSymbol, Pageable pageable) {
        log.info("Requesting history for asset: {}", assetSymbol);
        return priceHistoryRepository.findByAssetSymbol(assetSymbol, pageable)
                .map(priceHistoryMapper::toResponse);
    }
}
