package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByEmployeeCode(String employeeCode);

    boolean existsByEmployeeCode(String employeeCode);

    Optional<Employee> findByUserUsername(String username);
}