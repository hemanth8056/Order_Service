package com.example.Order_Service.controller;

import com.example.Order_Service.dtos.CreateOrderRequest;
import com.example.Order_Service.dtos.OrderResponse;
import com.example.Order_Service.entity.Orders;
import com.example.Order_Service.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {

    @Autowired
    private OrderService service;

    // CREATE ORDER
    @PostMapping
    public ResponseEntity<OrderResponse> placeOrder(@RequestBody CreateOrderRequest request) {

        log.info("Received request to create order for userId: {}", request.getUserId());
        log.debug("Order request payload: {}", request);

        OrderResponse response = service.createOrder(request);

        log.info("Order created successfully with orderId: {}", response.getOrderId());

        return ResponseEntity.ok(response);
    }

    // GET ORDER BY ORDER ID
    @GetMapping("/{orderId}")
    public ResponseEntity<Optional<Orders>> getByOrderId(@PathVariable Long orderId) {

        log.info("Fetching order by orderId: {}", orderId);

        Optional<Orders> order = service.findByOrderId(orderId);

        if (order.isPresent()) {
            log.info("Order found for orderId: {}", orderId);
        } else {
            log.warn("Order NOT found for orderId: {}", orderId);
        }

        return ResponseEntity.ok(order);
    }

    // GET ORDERS BY PRODUCT ID (with pagination)
    @GetMapping("/product/{productId}")
    public ResponseEntity<Page<Orders>> getOrdersByProductId(
            @PathVariable Long productId,
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {

        log.info("Fetching orders containing productId: {} with pagination: page={}, size={}",
                productId, pageable.getPageNumber(), pageable.getPageSize());

        Page<Orders> orders = service.getOrdersByProductId(productId, pageable);

        log.info("Total orders found for productId {}: {}", productId, orders.getTotalElements());

        return ResponseEntity.ok(orders);
    }
}