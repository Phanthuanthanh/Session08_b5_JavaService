package com.example.b5.aspect;

import com.example.b5.dto.OrderRequest;
import com.example.b5.entity.AccountBalance;
import com.example.b5.exception.InsufficientFundsException;
import com.example.b5.repository.AccountBalanceRepository;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository accountBalanceRepository;

    public BalanceValidationAspect(AccountBalanceRepository accountBalanceRepository) {
        this.accountBalanceRepository = accountBalanceRepository;
    }

    @Around("execution(* com.example.b5.service.PlaceOrderService.placeOrder(..))")
    public Object checkCashBalance(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String username = String.valueOf(args[0]);
        OrderRequest request = (OrderRequest) args[1];

        double requiredCash = request.getQuantity() * request.getPrice();
        AccountBalance balance = accountBalanceRepository.findById(username).orElse(null);
        double availableCash = balance == null ? 0.0 : balance.getCashAvailable();

        if (availableCash < requiredCash) {
            throw new InsufficientFundsException("User '" + username + "' has " + availableCash + " but needs " + requiredCash);
        }

        return joinPoint.proceed();
    }
}

