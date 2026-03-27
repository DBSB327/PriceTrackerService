package com.example.pricetrackerservice.controller;

import com.example.pricetrackerservice.dto.PriceHistoryResponse;
import com.example.pricetrackerservice.dto.PriceResponse;
import com.example.pricetrackerservice.enums.AssetSymbol;
import com.example.pricetrackerservice.enums.PriceSource;
import com.example.pricetrackerservice.service.PriceHistoryService;
import com.example.pricetrackerservice.service.PriceService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/price")
@Tag(name = "Price controller")
@RequiredArgsConstructor
public class PriceController {

    private final PriceService priceService;
    private final PriceHistoryService priceHistoryService;

    @GetMapping("/current")
    public ResponseEntity<PriceResponse> getPrice(@RequestParam AssetSymbol assetSymbol,
                                                  @RequestParam PriceSource source) {

        return ResponseEntity.ok(priceService.getCurrentPrices(assetSymbol, source));

    }


    @GetMapping("/history")
    public ResponseEntity<Page<PriceHistoryResponse>> getPriceHistory(@RequestParam AssetSymbol assetSymbol,
                                                                      @PageableDefault(size = 10, sort = "timestamp", direction = Sort.Direction.DESC) Pageable pageable){
        return ResponseEntity.ok(priceHistoryService.getHistory(assetSymbol, pageable));
    }

}
