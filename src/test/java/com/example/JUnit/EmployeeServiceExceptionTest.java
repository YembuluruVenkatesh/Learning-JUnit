package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;

import com.example.JUnit.service.EmployeeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceExceptionTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                service.getEmployee(999))

                .isInstanceOf(RuntimeException.class)

                .hasMessage("Employee Not Found");

        verify(repository)
                .findById(999);

    }
    @Test
    void shouldThrowException() {

        when(repository.findById(999))
                .thenReturn(Optional.empty());

        RuntimeException exception =
                Assertions.assertThrows(
                        RuntimeException.class,

                        () -> service.getEmployee(999));

        Assertions.assertEquals(
                "Employee Not Found",
                exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForNegativeSalary() {

        Employee employee =
                new Employee(
                        101,
                        "Venkatesh",
                        -1000);

        assertThatThrownBy(() ->
                service.saveEmployee(employee))

                .isInstanceOf(
                        IllegalArgumentException.class)

                .hasMessage(
                        "Salary cannot be negative");
    }

    @Test
    void shouldThrowExceptionWhenEmployeeIsNull() {

        assertThatThrownBy(() ->
                service.saveEmployee(null))

                .isInstanceOf(NullPointerException.class)

                .hasMessage("Employee cannot be null");
    }

    @Test
    void shouldThrowExceptionWhenDeletingUnknownEmployee() {

        when(repository.existsById(999))
                .thenReturn(false);

        assertThatThrownBy(() ->
                service.deleteEmployee(999))

                .isInstanceOf(RuntimeException.class)

                .hasMessage("Employee Not Found");

        verify(repository)
                .existsById(999);
    }

}