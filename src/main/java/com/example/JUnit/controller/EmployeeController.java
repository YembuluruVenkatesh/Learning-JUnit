package com.example.JUnit.controller;

import com.example.JUnit.model.Employee;
import com.example.JUnit.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public Employee getEmployee(
            @PathVariable Integer id) {

        return service.getEmployee(id);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }

    @PostMapping
    public Employee saveEmployee(
            @RequestBody Employee employee) {

        return service.saveEmployee(employee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(
            @PathVariable Integer id) {

        service.deleteEmployee(id);
    }

}