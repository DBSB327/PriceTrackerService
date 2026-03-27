package com.example.pricetrackerservice.mapper;

import com.example.pricetrackerservice.dto.PriceHistoryResponse;
import com.example.pricetrackerservice.model.PriceHistory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PriceHistoryMapper {
    PriceHistoryResponse toResponse(PriceHistory priceHistory);
}
