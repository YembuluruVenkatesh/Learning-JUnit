package com.example.JUnit.service;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceMockitoTest {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeServiceMockitoTest.class);

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeService service;

    @Test
    void shouldReturnEmployeeById() {

        log.info("========== Starting Test : shouldReturnEmployeeById ==========");

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        log.info("Created Test Employee : {}", employee.getName());


        when(repository.findById(101))
                .thenReturn(Optional.of(employee));

        log.info("Mocked repository.findById(101)");

        Employee result = service.getEmployee(101);

        log.info("Employee returned from service : {}", result);

        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals(101, result.getId()),
                () -> assertEquals("Venkatesh", result.getName()),
                () -> assertEquals(80000, result.getSalary())
        );

        verify(repository).findById(101);

        log.info("Verified repository.findById(101) invocation");

        log.info("========== Test Passed Successfully ==========");


    }

    @Test
    void shouldSaveEmployee() {

        log.info("========== shouldSaveEmployee ==========");

        Employee employee =
                new Employee(102, "Rahul", 90000);

        when(repository.save(employee))
                .thenReturn(employee);

        Employee savedEmployee =
                service.saveEmployee(employee);

        assertAll(

                () -> assertNotNull(savedEmployee),

                () -> assertEquals(102, savedEmployee.getId()),

                () -> assertEquals("Rahul", savedEmployee.getName()),

                () -> assertEquals(90000, savedEmployee.getSalary())

        );

        verify(repository).save(employee);

        log.info("Employee Saved Successfully");
    }

    @Test
    void shouldReturnAllEmployees() {

        log.info("========== shouldReturnAllEmployees ==========");

        List<Employee> employees = List.of(

                new Employee(101, "Venkatesh", 80000),

                new Employee(102, "Rahul", 90000)

        );

        when(repository.findAll())
                .thenReturn(employees);

        List<Employee> result =
                service.getAllEmployees();

        assertEquals(2, result.size());

        verify(repository).findAll();

        log.info("Employees Returned Successfully");
    }

    @Test
    void shouldDeleteEmployee() {

        log.info("========== shouldDeleteEmployee ==========");

        doNothing().when(repository)
                .deleteById(101);

        service.deleteEmployee(101);

        verify(repository).deleteById(101);

        log.info("Delete Verified Successfully");
    }

    @Test
    void shouldCallRepositoryOnce() {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.save(employee))
                .thenReturn(employee);

        service.saveEmployee(employee);

        verify(repository, times(1))
                .save(employee);
    }

    @Test
    void shouldNeverSaveEmployee() {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.findById(101))
                .thenReturn(Optional.of(employee));

        service.getEmployee(101);

        verify(repository, never())
                .save(any());
    }

    @Test
    void shouldNotInteractWithRepository() {

        verifyNoInteractions(repository);
    }

    @Test
    void shouldVerifyNoMoreInteractions() {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(repository.findById(101))
                .thenReturn(Optional.of(employee));

        service.getEmployee(101);

        verify(repository).findById(101);

        verifyNoMoreInteractions(repository);
    }
}