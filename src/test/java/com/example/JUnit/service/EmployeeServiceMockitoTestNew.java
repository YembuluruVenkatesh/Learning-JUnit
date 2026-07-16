package com.example.JUnit.service;

import com.example.JUnit.exception.EmployeeAlreadyExistsException;
import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceMockitoTestNew {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeServiceMockitoTestNew.class);

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void shouldThrowExceptionWhenEmployeeIsNull() {

        log.info("========== shouldThrowExceptionWhenEmployeeIsNull ==========");

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.saveEmployee(null)
                );


        assertEquals(
                "Employee cannot be null",
                exception.getMessage()
        );

        verify(repository, never()).save(any());

        log.info("Null Employee Validation Passed");

    }

    @Test
    void shouldThrowExceptionForNegativeSalary() {

        log.info("========== shouldThrowExceptionForNegativeSalary ==========");

        Employee employee =
                new Employee(101, "Venkatesh", -5000);

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.saveEmployee(employee)
                );

        assertEquals(
                "Salary cannot be negative",
                exception.getMessage()
        );

        verify(repository, never()).save(any());

        log.info("Negative Salary Validation Passed");

    }

    @Test
    void shouldThrowExceptionWhenEmployeeAlreadyExists() {

        log.info("========== shouldThrowExceptionWhenEmployeeAlreadyExists ==========");

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.findById(101))
                .thenReturn(Optional.of(employee));

        EmployeeAlreadyExistsException exception =
                assertThrows(
                        EmployeeAlreadyExistsException.class,
                        () -> service.saveEmployee(employee)
                );

        assertEquals(
                "Employee already exists",
                exception.getMessage()
        );

        verify(repository, never()).save(any());

        log.info("Duplicate Employee Validation Passed");

    }

    @Test
    void shouldSaveValidEmployeeSuccessfully() {

        log.info("========== shouldSaveValidEmployeeSuccessfully ==========");

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.findById(101))
                .thenReturn(Optional.empty());

        when(repository.save(employee))
                .thenReturn(employee);

        Employee result =
                service.saveEmployee(employee);

        assertAll(

                () -> assertNotNull(result),

                () -> assertEquals(101, result.getId()),

                () -> assertEquals("Venkatesh", result.getName()),

                () -> assertEquals(80000, result.getSalary())

        );

        verify(repository).findById(101);

        verify(repository).save(employee);

        log.info("Employee Saved Successfully");

    }


}
