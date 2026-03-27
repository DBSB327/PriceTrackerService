package com.example.pricetrackerservice.repository;

import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.model.PriceHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PriceHistoryRepository extends JpaRepository<PriceHistory,Long> {
    Page<PriceHistory> findByAssetSymbol(AssetSymbol assetSymbol, Pageable pageable);
}
