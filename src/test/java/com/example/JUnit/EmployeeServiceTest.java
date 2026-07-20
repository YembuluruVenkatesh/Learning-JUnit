package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import com.example.JUnit.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void shouldSaveEmployee() {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.save(employee))
                .thenReturn(employee);

        Employee result =
                service.saveEmployee(employee);

        assertThat(result).isNotNull();

        assertThat(result.getName())
                .isEqualTo("Venkatesh");

        verify(repository).save(employee);
    }

    @Test
    void shouldReturnEmployeeById() {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.findById(101))
                .thenReturn(Optional.of(employee));

        Employee result =
                service.getEmployee(101);

        assertThat(result.getId())
                .isEqualTo(101);

        verify(repository).findById(101);
    }

    @Test
    void shouldReturnAllEmployees() {

        List<Employee> employees = List.of(

                new Employee(101, "Venkatesh", 80000),

                new Employee(102, "Rahul", 90000)

        );

        when(repository.findAll())
                .thenReturn(employees);

        List<Employee> result =
                service.getAllEmployees();

        assertThat(result).hasSize(2);

        verify(repository).findAll();
    }

    @Test
    void shouldDeleteEmployee() {

        doNothing().when(repository)
                .deleteById(101);

        service.deleteEmployee(101);

        verify(repository).deleteById(101);
    }

    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                service.getEmployee(999))

                .isInstanceOf(RuntimeException.class)

                .hasMessage("Employee Not Found");

        verify(repository).findById(999);
    }

}