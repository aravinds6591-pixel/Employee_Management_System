package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.controller;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.EmployeeDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service.UserService;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/profile")
    public EmployeeDTO getUserProfile(Authentication authentication) {

        String username = authentication.getName();

        return userService.getUserProfile(username);
    }
}