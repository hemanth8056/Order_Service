package com.example.Order_Service.repository;

import com.example.Order_Service.entity.Orders;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Orders, Long> {

    Page<Orders> findByItemsProductId(Long productId, Pageable pageable);
}
