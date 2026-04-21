package com.example.Order_Service.dtos;

import com.example.Order_Service.entity.Orders;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateOrderRequest {
    private Long userId;
    private List<OrderItemRequest> items;


}
