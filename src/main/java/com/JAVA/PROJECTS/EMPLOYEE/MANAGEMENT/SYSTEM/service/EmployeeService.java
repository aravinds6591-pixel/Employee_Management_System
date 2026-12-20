package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.EmployeeDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.RegisterDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.EmployeeRepository;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.UserRepository;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.mapper.EmployeeMapper;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final EmployeeMapper employeeMapper;
    private final UserService userService;

    public EmployeeService(EmployeeRepository employeeRepository,
                           UserRepository userRepository,
                           EmployeeMapper employeeMapper,
                           UserService userService) {

        this.employeeRepository = employeeRepository;
        this.userRepository = userRepository;
        this.employeeMapper = employeeMapper;
        this.userService = userService;
    }

    // Add employee
    public void addEmployee(RegisterDTO dto) {
        userService.registerEmployee(dto);
    }

    // Get all employees
    public List<EmployeeDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toDTO)
                .toList();
    }

    // Get employee by ID
    public EmployeeDTO getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        return employeeMapper.toDTO(employee);
    }

    // Update employee
    public EmployeeDTO updateEmployee(Long id, EmployeeDTO dto) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setDepartment(dto.getDepartment());
        employee.setPhone(dto.getPhone());

        Employee updatedEmployee = employeeRepository.save(employee);

        return employeeMapper.toDTO(updatedEmployee);
    }

    // Delete employee
    @Transactional
    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        userRepository.delete(employee.getUser());
    }
}