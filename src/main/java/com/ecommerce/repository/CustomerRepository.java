package com.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.Customer;
 
// Handles CRUD operations for Customer entity
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // Example of custom finder method (optional)
    Customer findByEmail(String email);
}
