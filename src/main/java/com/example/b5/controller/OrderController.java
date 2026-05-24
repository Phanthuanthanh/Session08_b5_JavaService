package com.example.b5.controller;

import com.example.b5.dto.OrderRequest;
import com.example.b5.entity.StockOrder;
import com.example.b5.service.PlaceOrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderService placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<StockOrder> placeOrder(@RequestHeader("X-User") String username,
                                                 @Valid @RequestBody OrderRequest request) {
        StockOrder savedOrder = placeOrderService.placeOrder(username, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedOrder);
    }
}

