package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto;


import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDTO {
    private Long id;

    private String employeeCode;

    private String firstName;

    private String lastName;

    private String department;

    private String phone;
}
