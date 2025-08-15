package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Employee;
import com.hexaware.maverickbank.exception.InvalidDataException;
import com.hexaware.maverickbank.exception.OperationFailedException;
import com.hexaware.maverickbank.exception.ResourceNotFoundException;
import com.hexaware.maverickbank.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    @Autowired
    private EmployeeRepository repo;

    @Override
    public List<Employee> getAllEmployees() {
        logger.info("Fetching all employees");
        return repo.findAll();
    }

    @Override
    public Employee getEmployeeById(int id) {
        logger.info("Fetching employee with ID: {}", id);
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with ID " + id + " not found"));
    }

    @Override
    public Employee createEmployee(Employee employee) {
        logger.info("Creating new employee: {}", employee);
        if (employee.getName() == null || employee.getName().isBlank()) {
            throw new InvalidDataException("Employee name is required");
        }
        try {
            return repo.save(employee);
        } catch (Exception e) {
            logger.error("Failed to create employee: {}", e.getMessage());
            throw new OperationFailedException("Could not create employee");
        }
    }

    @Override
    public void deleteEmployee(int id) {
        logger.info("Deleting employee with ID: {}", id);
        Employee existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee with ID " + id + " not found"));
        try {
            repo.delete(existing);
            logger.info("Employee deleted successfully");
        } catch (Exception e) {
            logger.error("Failed to delete employee: {}", e.getMessage());
            throw new OperationFailedException("Could not delete employee");
        }
    }
}
