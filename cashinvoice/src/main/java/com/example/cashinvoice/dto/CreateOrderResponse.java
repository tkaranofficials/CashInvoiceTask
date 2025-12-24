package com.example.cashinvoice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateOrderResponse {

    private String orderId;
    private String status;
}
