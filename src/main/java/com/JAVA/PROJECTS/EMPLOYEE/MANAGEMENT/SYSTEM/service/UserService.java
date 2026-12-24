package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.EmployeeRegistrationDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.User;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.EmployeeRepository;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final EmployeeRepository employeeRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       EmployeeRepository employeeRepository,
                       PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.employeeRepository = employeeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerUser(EmployeeRegistrationDTO dto) {

        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        // Create User account
        User user = new User();

        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole("USER");

        userRepository.save(user);

        // Create Employee profile
        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setDepartment(dto.getDepartment());

        // Connect Employee with User
        employee.setUser(user);

        employeeRepository.save(employee);

        return user;
    }

    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
