package com.example.employee_management_api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.employee_management_api.model.Employee;

@Service
public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeService() {
        employees.add(new Employee(1, "Senthur siva", "DevOps+GenAi", 2000000));
        employees.add(new Employee(2, "John david", "Testing+Ai", 1500000));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }
}