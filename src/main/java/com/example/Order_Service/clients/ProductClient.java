package com.example.Order_Service.clients;

import com.example.Order_Service.dtos.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service", url = "http://localhost:8082")
public interface ProductClient {

    @GetMapping("/product/{id}")   // ✅ FIXED
    ProductDTO getProduct(@PathVariable("id") Long id);
}