package com.example.b5.config;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TradingConfig {

    @Bean
    public Clock tradingClock() {
        return Clock.systemDefaultZone();
    }
}

