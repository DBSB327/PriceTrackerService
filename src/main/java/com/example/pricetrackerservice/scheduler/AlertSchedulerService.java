package com.example.pricetrackerservice.scheduler;

import com.example.pricetrackerservice.enums.Direction;
import com.example.pricetrackerservice.enums.Status;
import com.example.pricetrackerservice.model.Alert;
import com.example.pricetrackerservice.repository.AlertRepository;
import com.example.pricetrackerservice.service.PriceHistoryService;
import com.example.pricetrackerservice.service.PriceService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlertSchedulerService {

    private final AlertRepository alertRepository;
    private final PriceService priceService;
    private final PriceHistoryService priceHistoryService;

    @Scheduled(fixedRate = 60000)
    public void checkAlerts(){
        log.info("Checking alerts...");

        List<Alert> alerts = alertRepository.findByStatus(Status.ACTIVE);

        for(Alert alert : alerts){
            try{
                processAlert(alert);
            }
            catch(Exception e){
                log.error("Error processing alert with id = {} : {}", alert.getId(), e.getMessage());
            }
        }
    }

    @Transactional
    public void processAlert(Alert alert){
        BigDecimal currentPrice = priceService.getCurrentPrices(alert.getAssetSymbol(), alert.getPriceSource()).getPrice();

        priceHistoryService.logPrice(alert.getAssetSymbol(), currentPrice, alert.getPriceSource());

        boolean shoudlTrigger = false;

        if(alert.getDirection() == Direction.ABOVE){
            shoudlTrigger = currentPrice.compareTo(alert.getPrice()) > 0;
        } else if(alert.getDirection() == Direction.BELOW){
            shoudlTrigger = currentPrice.compareTo(alert.getPrice()) < 0;
        }

        if(shoudlTrigger){
            alert.setStatus(Status.TRIGGERED);
            alertRepository.save(alert);

            log.info("Alert TRIGGERED: id = {}, asset = {}, price = {}", alert.getId(), alert.getAssetSymbol(), alert.getPrice());
        }
    }
}
