package com.example.b5.dto;

import com.example.b5.validation.MultipleOf100;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderRequest {

    @NotBlank(message = "stockCode is required")
    @Pattern(regexp = "^[A-Z]{3}$", message = "stockCode must contain exactly 3 uppercase letters")
    private String stockCode;

    @NotNull(message = "quantity is required")
    @Positive(message = "quantity must be greater than 0")
    @MultipleOf100(message = "quantity must be a multiple of 100")
    private Integer quantity;

    @NotNull(message = "price is required")
    @Positive(message = "price must be greater than 0")
    private Double price;

    @NotBlank(message = "orderType is required")
    @Pattern(regexp = "^(BUY|SELL)$", message = "orderType must be BUY or SELL")
    private String orderType;
}

