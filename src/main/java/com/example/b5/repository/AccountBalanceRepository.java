package com.example.b5.repository;

import com.example.b5.entity.AccountBalance;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository extends JpaRepository<AccountBalance, String> {
}

