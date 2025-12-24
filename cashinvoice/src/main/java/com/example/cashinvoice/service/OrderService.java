package com.example.cashinvoice.service;

import com.example.cashinvoice.dto.CreateOrderRequest;
import com.example.cashinvoice.exception.OrderNotFoundException;
import com.example.cashinvoice.model.Order;
import com.example.cashinvoice.repository.OrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);
    private final OrderRepository repository;
    private final ObjectMapper mapper;

    public OrderService(OrderRepository repository , ObjectMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;

    }

    public Order create(CreateOrderRequest request) {
        log.info("Creating order for customer {}", request.getCustomerId());

        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setCustomerId(request.getCustomerId());
        order.setProduct(request.getProduct());
        order.setAmount(request.getAmount());
        order.setCreatedAt(Instant.now());

        repository.save(order);
        writeOrderToFile(order);

        return order;
    }

    public Order getById(String orderId) {
        return repository.findById(orderId)
                .orElseThrow(() ->
                        new OrderNotFoundException("Order not found with id: " + orderId));
    }

    public List<Order> getByCustomer(String customerId) {
        return repository.findByCustomerId(customerId);
    }

    private void writeOrderToFile(Order order) {
        try {
            File dir = new File("input/orders");
            dir.mkdirs();
            File file = new File(dir, "order-" + order.getOrderId() + ".json");
            mapper.writeValue(file, order);
        } catch (Exception e) {
            log.error("Failed to write order file", e);
        }
    }
}
