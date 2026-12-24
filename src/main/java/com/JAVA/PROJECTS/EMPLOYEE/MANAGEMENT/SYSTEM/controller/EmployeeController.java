package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.controller;

import org.springframework.ui.Model;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.service.EmployeeService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;



@Controller
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    // Get all employees
    @GetMapping("/employees")
    public String getAllEmployees(Model model) {

        model.addAttribute("employees", employeeService.getAllEmployees());
        return "employee-list";
    }

    // Employee registration form
    @GetMapping("/employees/new")
    public String showAddForm(Model model) {

        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    // Create a Employee
    @PostMapping("/employees")
    public String saveEmployee(@ModelAttribute Employee employee) {

        employeeService.saveEmployee(employee);
        return "redirect:/employees";
    }

    //  Edit Employee information
    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {

        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        return "employee-form";
    }

    // Update an employee
    @PostMapping("/employees/update/{id}")
    public String updateEmployee(@PathVariable int id, @ModelAttribute Employee employee) {

        employeeService.updateEmployee(id, employee);
        return "redirect:/employees";
    }

    // Delete an employee
    @PostMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable int id) {

        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }
}