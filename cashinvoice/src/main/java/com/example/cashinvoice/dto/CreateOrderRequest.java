package com.example.cashinvoice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateOrderRequest {

    @NotBlank(message = "customerId must not be blank")
    private String customerId;

    @NotBlank(message = "product must not be blank")
    private String product;

    @Positive(message = "amount must be greater than 0")
    private double amount;
}
