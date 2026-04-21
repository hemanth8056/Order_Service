package com.example.Order_Service.service;

import com.example.Order_Service.clients.ProductClient;
import com.example.Order_Service.dtos.CreateOrderRequest;
import com.example.Order_Service.dtos.OrderItemRequest;
import com.example.Order_Service.dtos.OrderResponse;
import com.example.Order_Service.dtos.ProductDTO;
import com.example.Order_Service.entity.OrderItem;
import com.example.Order_Service.entity.OrderStatus;
import com.example.Order_Service.entity.Orders;
import com.example.Order_Service.repository.OrderRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ProductClient productClient;

    // GET ORDER BY ID
    public Optional<Orders> findByOrderId(Long id) {
        log.info("Fetching order by id: {}", id);
        return orderRepo.findById(id);
    }

    // GET ORDERS BY PRODUCT ID
    public Page<Orders> getOrdersByProductId(Long productId, Pageable pageable) {
        log.info("Fetching orders for productId: {}", productId);
        return orderRepo.findByItemsProductId(productId, pageable);
    }

    // CREATE ORDER
    @Transactional
    public OrderResponse createOrder(CreateOrderRequest request) {

        log.info("Creating order for userId: {} with {} items",
                request.getUserId(),
                request.getItems().size());

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> itemList = new ArrayList<>();

        for (OrderItemRequest reqItem : request.getItems()) {

            log.debug("Fetching product details for productId: {}", reqItem.getProductId());

            ProductDTO product = productClient.getProduct(reqItem.getProductId());

            if (product == null || product.getAmount() == null) {
                log.error("Product not found or invalid price for productId: {}", reqItem.getProductId());
                throw new RuntimeException("Product or price not found for id: " + reqItem.getProductId());
            }

            BigDecimal subtotal = product.getAmount()
                    .multiply(BigDecimal.valueOf(reqItem.getQuantity()));

            log.debug("ProductId: {}, Price: {}, Quantity: {}, Subtotal: {}",
                    product.getProductId(),
                    product.getAmount(),
                    reqItem.getQuantity(),
                    subtotal);

            totalAmount = totalAmount.add(subtotal);

            OrderItem orderItem = OrderItem.builder()
                    .productId(product.getProductId())
                    .productName(product.getProductName())
                    .price(product.getAmount())
                    .quantity(reqItem.getQuantity())
                    .subtotal(subtotal)
                    .build();

            itemList.add(orderItem);
        }

        log.info("Total order amount calculated: {}", totalAmount);

        Orders order = Orders.builder()
                .userId(request.getUserId())
                .totalAmount(totalAmount)
                .status(OrderStatus.CREATED)
                .createdAt(LocalDateTime.now())
                .build();

        itemList.forEach(item -> item.setOrder(order));
        order.setItems(itemList);

        Orders savedOrder = orderRepo.save(order);

        log.info("Order created successfully with orderId: {}", savedOrder.getId());

        return new OrderResponse(savedOrder.getId(), savedOrder.getStatus().name());
    }
}