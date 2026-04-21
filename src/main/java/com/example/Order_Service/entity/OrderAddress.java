package com.example.Order_Service.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_address")
public class OrderAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    private String fullName;

    private String phone;   // String is safer than int

    private String addressLine1;
    private String city;
    private String state;
    private String zipCode;
    private String country;

    @Enumerated(EnumType.STRING)
    private AddressType type;

    // getters and setters
}