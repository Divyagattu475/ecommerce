package com.ecommerce.service;

import com.ecommerce.entity.Customer;
import com.ecommerce.exception.ResourceNotFoundException;
import com.ecommerce.repository.CustomerRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
@Service
public class CustomerService {
 
    @Autowired
    private CustomerRepository customerRepository;
 
    // Create customer
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
 
    // Get customer by ID
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
    }

	public List<Customer> getAllCustomers() {
		// TODO Auto-generated method stub
		return null;
	}
}
 
 
    