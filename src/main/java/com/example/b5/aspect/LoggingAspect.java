package com.example.b5.aspect;

import com.example.b5.dto.OrderRequest;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Around("execution(* com.example.b5.service.PlaceOrderService.placeOrder(..))")
    public Object logIncomingRequest(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String username = args.length > 0 ? String.valueOf(args[0]) : "unknown";
        OrderRequest request = args.length > 1 && args[1] instanceof OrderRequest orderRequest ? orderRequest : null;
        System.out.println("[LoggingAspect] X-User=" + username + ", request=" + request);
        return joinPoint.proceed();
    }
}

