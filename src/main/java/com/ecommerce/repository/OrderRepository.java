package com.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.Order;

import java.util.List;
 
// Handles CRUD operations for Orders
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Custom finder: Get all orders for a particular customer
    List<Order> findByCustomerId(Long customerId);

	List<Order> findByCustomer_Id(Long customerId);
 
}