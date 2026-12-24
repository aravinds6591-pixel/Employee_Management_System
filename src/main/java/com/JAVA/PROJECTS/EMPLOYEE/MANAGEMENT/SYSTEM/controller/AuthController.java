
package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.controller;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.EmployeeRegistrationDTO;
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

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {

        model.addAttribute("registration", new EmployeeRegistrationDTO());

        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @ModelAttribute("registration") EmployeeRegistrationDTO dto) {

        userService.registerUser(dto);

        return "redirect:/login?registered";
    }
}
