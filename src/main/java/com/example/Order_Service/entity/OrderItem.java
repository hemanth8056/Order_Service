package com.example.Order_Service.entity;

import jakarta.persistence.*;
import com.example.Order_Service.entity.Orders;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ❌ REMOVE THIS LINE
    // private Long orderId;

    private Long productId;
    private String productName;
    private BigDecimal price;

    private int quantity;
    private BigDecimal subtotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name ="order_id")
    private Orders order;
}