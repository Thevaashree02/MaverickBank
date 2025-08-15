package com.hexaware.maverickbank.repository;

import com.hexaware.maverickbank.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
