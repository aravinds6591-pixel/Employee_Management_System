package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository)
    {
        this.employeeRepository = employeeRepository;
    }

    // Add Employee
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // View All Employees
    public List<Employee> getAllEmployees()
    {
        return employeeRepository.findAll();
    }

    // View Employee By ID
    public Employee getEmployeeById(int id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // Update Employee
    public Employee updateEmployee(int id, Employee employee) {

        Employee existingEmployee = getEmployeeById(id);

        existingEmployee.setFirstName(employee.getFirstName());
        existingEmployee.setLastName(employee.getLastName());
        existingEmployee.setEmail(employee.getEmail());
        existingEmployee.setDepartment(employee.getDepartment());


        return employeeRepository.save(existingEmployee);
    }

    // Delete Employee
    public void deleteEmployee(int id) {

        Employee employee = getEmployeeById(id);

        employeeRepository.delete(employee);
    }
}
