package com.example.b5.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "account_balance")
public class AccountBalance {

    @Id
    @Column(nullable = false, length = 100)
    private String username;

    @Column(name = "cash_available", nullable = false)
    private Double cashAvailable;
}

