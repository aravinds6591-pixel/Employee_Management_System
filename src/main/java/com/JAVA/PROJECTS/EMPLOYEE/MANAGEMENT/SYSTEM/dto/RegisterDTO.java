package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterDTO {

    // User information
    private String username;
    private String email;
    private String password;

    // Employee information
    private String firstName;
    private String lastName;
    private String department;
    private String phone;

}
