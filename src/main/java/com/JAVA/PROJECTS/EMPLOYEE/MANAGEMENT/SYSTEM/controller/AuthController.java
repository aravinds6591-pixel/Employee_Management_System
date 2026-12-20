package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.controller;


import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.RegisterDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service.UserService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    // Display registration page
    @GetMapping("/register")
    public String showRegisterForm(Model model) {

        model.addAttribute("registerDTO", new RegisterDTO());

        return "register";
    }

    // Process registration form
    @PostMapping("/register")
    public String registerEmployee(
            @ModelAttribute("registerDTO") RegisterDTO dto) {

        userService.registerEmployee(dto);

        return "redirect:/login";
    }
}
