package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.mapper;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.dto.EmployeeDTO;
import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    // Convert Employee Entity into EmployeeDTO
    public EmployeeDTO toDTO(Employee employee) {

        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(employee.getId());
        dto.setEmployeeCode(employee.getEmployeeCode());
        dto.setFirstName(employee.getFirstName());
        dto.setLastName(employee.getLastName());
        dto.setDepartment(employee.getDepartment());
        dto.setPhone(employee.getPhone());

        return dto;
    }

    // Convert EmployeeDTO into Employee Entity
    public Employee toEntity(EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setId(dto.getId());
        employee.setEmployeeCode(dto.getEmployeeCode());
        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setDepartment(dto.getDepartment());
        employee.setPhone(dto.getPhone());

        return employee;
    }
}

