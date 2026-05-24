package com.example.b5.service;

import com.example.b5.dto.OrderRequest;
import com.example.b5.entity.StockOrder;
import com.example.b5.exception.MarginViolationException;
import com.example.b5.repository.StockOrderRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PlaceOrderService {

    private static final double REFERENCE_PRICE = 100.0;

    private final StockOrderRepository stockOrderRepository;

    @Transactional
    public StockOrder placeOrder(String username, OrderRequest request) {
        double deviation = Math.abs(request.getPrice() - REFERENCE_PRICE) / REFERENCE_PRICE;
        if (deviation > 0.07) {
            throw new MarginViolationException("Price must stay within 7% of the reference price 100.0");
        }

        StockOrder order = new StockOrder();
        order.setStockCode(request.getStockCode());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setOrderType(request.getOrderType());
        return stockOrderRepository.save(order);
    }
}

