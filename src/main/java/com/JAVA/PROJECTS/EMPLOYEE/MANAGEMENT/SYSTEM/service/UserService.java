package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.EmployeeDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.RegisterDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Role;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.User;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.mapper.EmployeeMapper;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.EmployeeRepository;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       EmployeeRepository employeeRepository,
                       EmployeeMapper employeeMapper,
                       PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
        this.passwordEncoder = passwordEncoder;
    }

    // Employee registration
    @Transactional
    public void registerEmployee(RegisterDTO dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.USER);

        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setDepartment(dto.getDepartment());
        employee.setPhone(dto.getPhone());

        String employeeCode = "EMP" + System.currentTimeMillis();

        employee.setEmployeeCode(employeeCode);

        user.setEmployee(employee);
        employee.setUser(user);

        userRepository.save(user);
    }

    // Get logged-in user's profile
    public EmployeeDTO getUserProfile(String username) {

        Employee employee = employeeRepository.findByUserUsername(username)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found"));

        return employeeMapper.toDTO(employee);
    }
}