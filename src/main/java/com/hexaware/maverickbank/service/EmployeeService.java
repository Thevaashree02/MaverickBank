package com.hexaware.maverickbank.service;

import com.hexaware.maverickbank.entities.Employee;
import java.util.List;

public interface EmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    Employee createEmployee(Employee emp);
    void deleteEmployee(int id);
}
