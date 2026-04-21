package com.example.Order_Service.repository;

import com.example.Order_Service.entity.OrderItem;
import com.example.Order_Service.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepo extends JpaRepository<OrderItem, Long> {

     List<OrderItem> findByProductId(Long productId);
}
