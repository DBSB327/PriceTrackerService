package com.example.pricetrackerservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PriceTrackerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PriceTrackerServiceApplication.class, args);
    }

}
