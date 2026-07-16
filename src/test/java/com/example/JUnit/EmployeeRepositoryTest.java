package com.example.JUnit.repository;

import com.example.JUnit.model.Employee;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository repository;

    @Test
    @DisplayName("Save Employee")
    void shouldSaveEmployee() {

        Employee employee =
                new Employee(101,
                        "Venkatesh",
                        80000);

        Employee savedEmployee =
                repository.save(employee);

        assertThat(savedEmployee).isNotNull();

        assertThat(savedEmployee.getId())
                .isEqualTo(101);

        assertThat(savedEmployee.getName())
                .isEqualTo("Venkatesh");

        assertThat(savedEmployee.getSalary())
                .isEqualTo(80000);
    }

    @Test
    @DisplayName("Find Employee By Id")
    void shouldFindEmployeeById() {

        Employee employee =
                new Employee(101,
                        "Venkatesh",
                        80000);

        repository.save(employee);

        Optional<Employee> result =
                repository.findById(101);

        assertThat(result.isPresent()).isTrue();

        assertThat(result.get().getName())
                .isEqualTo("Venkatesh");
    }

    @Test
    @DisplayName("Find All Employees")
    void shouldFindAllEmployees() {

        repository.save(
                new Employee(101,
                        "Venkatesh",
                        80000));

        repository.save(
                new Employee(102,
                        "Rahul",
                        90000));

        List<Employee> employees =
                repository.findAll();

        assertThat(employees)
                .hasSize(2);

        assertThat(employees.get(0).getName())
                .isEqualTo("Venkatesh");

        assertThat(employees.get(1).getName())
                .isEqualTo("Rahul");
    }

    @Test
    @DisplayName("Update Employee")
    void shouldUpdateEmployee() {

        Employee employee =
                new Employee(101,
                        "Venkatesh",
                        80000);

        repository.save(employee);

        Employee dbEmployee =
                repository.findById(101).get();

        dbEmployee.setSalary(90000);

        repository.save(dbEmployee);

        Employee updated =
                repository.findById(101).get();

        assertThat(updated.getSalary())
                .isEqualTo(90000);
    }

    @Test
    @DisplayName("Delete Employee")
    void shouldDeleteEmployee() {

        Employee employee =
                new Employee(101,
                        "Venkatesh",
                        80000);

        repository.save(employee);

        repository.deleteById(101);

        Optional<Employee> result =
                repository.findById(101);

        assertThat(result.isEmpty()).isTrue();
    }

}