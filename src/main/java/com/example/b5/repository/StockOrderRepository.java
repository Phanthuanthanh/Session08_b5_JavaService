package com.example.b5.repository;

import com.example.b5.entity.StockOrder;

import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOrderRepository extends JpaRepository<StockOrder, Long> {
}

