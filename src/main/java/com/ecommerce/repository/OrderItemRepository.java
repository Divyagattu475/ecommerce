package com.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.OrderItem;

import java.util.List;
 
// Handles CRUD operations for Order Items
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    
}
