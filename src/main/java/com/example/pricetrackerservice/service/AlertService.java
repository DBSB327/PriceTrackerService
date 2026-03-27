package com.example.pricetrackerservice.service;


import com.example.pricetrackerservice.dto.AlertRequest;
import com.example.pricetrackerservice.dto.AlertResponse;
import com.example.pricetrackerservice.enums.Status;
import com.example.pricetrackerservice.exception.AlertNotFoundException;
import com.example.pricetrackerservice.exception.UnauthorizedActionException;
import com.example.pricetrackerservice.mapper.AlertMapper;
import com.example.pricetrackerservice.model.Alert;
import com.example.pricetrackerservice.repository.AlertRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlertService {

    private final AlertRepository alertRepository;
    private final AlertMapper alertMapper;
    private final UserService userService;

    @Transactional
    public AlertResponse createAlert (AlertRequest request) {
        var user = userService.getCurrentUser();
        Alert alert = alertMapper.toEntity(request);
        alert.setUser(user);
        alert.setStatus(Status.ACTIVE);
        alert.setCreatedAt(LocalDateTime.now());

        var saved = alertRepository.save(alert);
        log.info("Created alert {} for user {}", saved.getId(), user.getId());
        return alertMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public Page<AlertResponse> getUserAlerts (Status status, Pageable pageable) {
        Long userId = userService.getCurrentUserId();
        log.info("User {} is checking alerts. Filter: {}", userId, status);

        Page<Alert> alerts;
        if(status != null){
            alerts = alertRepository.findByUserIdAndStatus(userId, status, pageable);
        } else {
            alerts = alertRepository.findByUserId(userId, pageable);
        }

        return alerts.map(alertMapper::toResponse);
    }

    @Transactional
    public void deleteAlert(Long alertId){
        var user = userService.getCurrentUser();

        var alert = alertRepository.findById(alertId)
                .orElseThrow(() -> new AlertNotFoundException(alertId));

        if (!alert.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedActionException("You can only delete your own alerts");
        }

        alertRepository.deleteById(alertId);
        log.info("Deleted alert {} for user {}", alertId, user.getId());

    }


}
