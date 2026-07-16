package com.example.JUnit.controller;

import com.example.JUnit.model.Employee;
import com.example.JUnit.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<Employee> getEmployee(@PathVariable Integer id) {

        Employee employee = service.getEmployee(id);

        if (employee == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(employee);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {

        return service.getAllEmployees();
    }

    @PostMapping
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){

        Employee saved =
                service.saveEmployee(employee);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Integer id) {

        service.deleteEmployee(id);

        return ResponseEntity.ok("Employee Deleted");
    }

    @PutMapping
    public Employee updateEmployee(@RequestBody Employee employee){

        return service.updateEmployee(employee);

    }

}