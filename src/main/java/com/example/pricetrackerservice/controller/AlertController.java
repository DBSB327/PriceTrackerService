package com.example.pricetrackerservice.controller;

import com.example.pricetrackerservice.dto.AlertRequest;
import com.example.pricetrackerservice.dto.AlertResponse;
import com.example.pricetrackerservice.enums.Status;
import com.example.pricetrackerservice.service.AlertService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@Tag(name = "Alert controller")
@RequiredArgsConstructor
public class AlertController {

    private final AlertService alertService;

    @PostMapping
    public ResponseEntity<AlertResponse> createAlert(@Valid @RequestBody AlertRequest request){
        return ResponseEntity.ok(alertService.createAlert(request));
    }

    @GetMapping
    public ResponseEntity<Page<AlertResponse>> getUserAlerts(@RequestParam(required = false) Status status,
                                                             @PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable){
        return ResponseEntity.ok(alertService.getUserAlerts(status, pageable));
    }

    @DeleteMapping("/{alertId}")
    public ResponseEntity<Void> deleteAlert(@PathVariable Long alertId){
        alertService.deleteAlert(alertId);
        return ResponseEntity.noContent().build();
    }
}
