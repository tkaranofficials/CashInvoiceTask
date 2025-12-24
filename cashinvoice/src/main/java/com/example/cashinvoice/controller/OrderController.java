package com.example.cashinvoice.controller;

import com.example.cashinvoice.dto.ApiResponse;
import com.example.cashinvoice.dto.CreateOrderRequest;
import com.example.cashinvoice.dto.CreateOrderResponse;
import com.example.cashinvoice.model.Order;
import com.example.cashinvoice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateOrderResponse>> create(
            @Valid @RequestBody CreateOrderRequest request) {

        Order order = service.create(request);

        CreateOrderResponse response =
                new CreateOrderResponse(order.getOrderId(), "CREATED");

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Order created successfully",
                        response
                ));
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<Order>> getById(
            @PathVariable String orderId) {

        Order order = service.getById(orderId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Order fetched successfully",
                        order
                )
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> getByCustomer(
            @RequestParam String customerId) {

        List<Order> orders = service.getByCustomer(customerId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Orders fetched successfully",
                        orders
                )
        );
    }
}
