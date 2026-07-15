package com.example.JUnit.service;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private static final Logger log =  LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee saveEmployee(Employee employee) {

        log.info("Saving Employee : {}", employee);

        return repository.save(employee);
    }

    public Employee getEmployee(Integer id) {

        log.info("Fetching Employee with ID : {}", id);

        return repository.findById(id).orElse(null);
    }

    public List<Employee> getAllEmployees() {

        log.info("Fetching All Employees");

        return repository.findAll();
    }

    public Employee updateEmployee(Employee employee) {

        log.info("Updating Employee : {}", employee);

        return repository.save(employee);
    }

    public void deleteEmployee(Integer id) {

        log.info("Deleting Employee : {}", id);

        repository.deleteById(id);
    }

}