package com.example.JUnit.repository;

import com.example.JUnit.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository
        extends JpaRepository<Employee,Integer> {

}