package com.ecommerce.service;

import com.ecommerce.entity.Customer;
import com.ecommerce.util.CustomerFileStorage;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private List<Customer> customers = CustomerFileStorage.load();
    private Long idCounter = 1L;

    public CustomerService() {
        // Set idCounter to max existing id + 1
        customers.stream()
                .mapToLong(Customer::getId)
                .max()
                .ifPresent(max -> idCounter = max + 1);
    }

    private void persist() {
        CustomerFileStorage.save(customers);
    }

    public Customer register(Customer customer) {
        // Check duplicate email
        boolean emailExists = customers.stream()
                .anyMatch(c -> c.getEmail().equalsIgnoreCase(customer.getEmail()));
        if (emailExists) {
            throw new RuntimeException("Customer with this email already exists");
        }
        customer.setId(idCounter++);
        customers.add(customer);
        persist();
        return customer;
    }

    public Customer getById(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public boolean exists(Long customerId) {
        return customers.stream().anyMatch(c -> c.getId().equals(customerId));
    }
}