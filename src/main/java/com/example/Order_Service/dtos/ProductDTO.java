package com.example.Order_Service.dtos;

import java.math.BigDecimal;

public class ProductDTO {

    private Long productId;
    private String productName;
    private BigDecimal amount;
    private int stock;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}