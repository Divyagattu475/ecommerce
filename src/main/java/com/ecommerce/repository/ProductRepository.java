package com.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.entity.Product;

import java.util.List;
 
// Handles CRUD operations for Product entity
public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
