package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Customer;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class CustomerServiceImpl implements CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerServiceImpl.class);

    @Autowired
    private CustomerRepository repo;

    @Override
    public List<Customer> getAllCustomers() {
        logger.info("Fetching all customers");
        return repo.findAll();
    }

    @Override
    public Customer getCustomerById(int id) {
        logger.info("Fetching customer with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer with ID " + id + " not found"));
    }

    @Override
    public Customer createCustomer(Customer customer) {
        logger.info("Creating new customer: {}", customer);
        if (customer.getName() == null || customer.getName().isEmpty()) {
            throw new InvalidDataException("Customer name is required");
        }
        try {
            return repo.save(customer);
        } catch (Exception e) {
            logger.error("Failed to create customer: {}", e.getMessage());
            throw new OperationFailedException("Could not create customer");
        }
    }
    
    

    @Override
    public void deleteCustomer(int id) {
        logger.info("Deleting customer with ID: {}", id);
        Customer existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Customer deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete customer: {}", e.getMessage());
            throw new OperationFailedException("Could not delete customer");
        }
    }
}
