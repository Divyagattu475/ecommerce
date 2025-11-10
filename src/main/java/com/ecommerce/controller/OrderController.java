package com.ecommerce.controller;

import com.ecommerce.entity.Order;
import com.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/orders")
public class OrderController {
 
    @Autowired
    private OrderService orderService;
 
    // Place a new order
    @PostMapping
    public Order placeOrder(@RequestBody Order order) {
        return orderService.placeOrder(order);
    }
 
    // Get order by ID
    @GetMapping("/{id}")
    public Order getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id);
    }
 
    // Get all orders by customer ID
    @GetMapping
    public List<Order> getOrdersByCustomer(@RequestParam("customerId") Long customerId) {
        return orderService.getOrdersByCustomerId(customerId);
    }
}
 