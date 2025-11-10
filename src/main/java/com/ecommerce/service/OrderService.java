package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.Customer;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecommerce.entity.OrderStatus;
 
import java.time.LocalDateTime;
import java.util.List;

 
@Service
public class OrderService {
 
    @Autowired
    private OrderRepository orderRepository;
 
    @Autowired
    private CustomerRepository customerRepository;
 
    @Autowired
    private ProductRepository productRepository;
 
    // ✅ 1. Place a new order
    public Order placeOrder(Long customerId, List<OrderItemRequest> items) {
        // Step 1: Find the customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + customerId));
 
        // Step 2: Create new order
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
 
        // Step 3: Add all items to the order
        for (OrderItemRequest req : items) {
            Product product = productRepository.findById(req.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found with ID: " + req.getProductId()));
 
            if (product.getStockQuantity() < req.getQuantity()) {
                throw new RuntimeException("Not enough stock for product: " + product.getName());
            }
 
            // Create OrderItem
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(req.getQuantity());
            item.setUnitPrice(product.getPrice());
 
            // ✅ Add item to order (this avoids NullPointer)
            order.addOrderItem(item);
 
            // Update product stock
            product.setStockQuantity(product.getStockQuantity() - req.getQuantity());
            productRepository.save(product);
        }
 
        // Step 4: Save the order (Cascade saves items)
        return orderRepository.save(order);
    }
 
    // ✅ 2. Get order by ID
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found with ID: " + orderId));
    }
 
    // ✅ 3. Get all orders for a customer
    public List<Order> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomer_Id(customerId);
    }
 
    // ✅ Request class for placing order items
    public static class OrderItemRequest {
        private Long productId;
        private int quantity;
 
        public Long getProductId() {
            return productId;
        }
 
        public void setProductId(Long productId) {
            this.productId = productId;
        }
 
        public int getQuantity() {
            return quantity;
        }
 
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }
    }

	public Order placeOrder(Order order) {
		// TODO Auto-generated method stub
		return null;
	}
}
  