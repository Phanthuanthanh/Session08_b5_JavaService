package com.example.b5.aspect;

import java.time.Clock;
import java.time.LocalTime;

import com.example.b5.exception.MarketClosedException;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    private static final LocalTime MARKET_OPEN = LocalTime.of(9, 0);
    private static final LocalTime MARKET_CLOSE = LocalTime.of(15, 0);

    private final Clock clock;

    public TradingTimeAspect(Clock clock) {
        this.clock = clock;
    }

    @Around("execution(* com.example.b5.service.PlaceOrderService.placeOrder(..))")
    public Object checkTradingHours(ProceedingJoinPoint joinPoint) throws Throwable {
        LocalTime currentTime = LocalTime.now(clock);
        if (currentTime.isBefore(MARKET_OPEN) || currentTime.isAfter(MARKET_CLOSE)) {
            throw new MarketClosedException("Trading is only allowed between 09:00 and 15:00. Current time: " + currentTime);
        }
        return joinPoint.proceed();
    }
}

