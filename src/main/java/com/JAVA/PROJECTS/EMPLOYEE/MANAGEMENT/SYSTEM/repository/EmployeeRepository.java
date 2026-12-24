package com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.repository;

import com.JAVA.PROJECTS.EMPLOYEE.MANAGEMENT.SYSTEM.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EmployeeRepository extends JpaRepository<Employee, Integer> {


}