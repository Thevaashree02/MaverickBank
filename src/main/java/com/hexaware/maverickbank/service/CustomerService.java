package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Customer;
import java.util.List;

public interface CustomerService {
    List<Customer> getAllCustomers();
    Customer getCustomerById(int id);
    Customer createCustomer(Customer customer);
    void deleteCustomer(int id);
}
