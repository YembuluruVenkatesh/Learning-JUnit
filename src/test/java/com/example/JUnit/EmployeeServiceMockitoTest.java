package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import com.example.JUnit.service.EmployeeService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.ArgumentCaptor;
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

    @Test
    void shouldSaveEmployeeUsingAnyMatcher() {

        log.info("========== shouldSaveEmployeeUsingAnyMatcher ==========");

        Employee employee = new Employee(103, "Kiran", 85000);

        when(repository.save(any(Employee.class)))
                .thenReturn(employee);

        Employee result = service.saveEmployee(employee);

        assertAll(
                () -> assertNotNull(result),
                () -> assertEquals(103, result.getId()),
                () -> assertEquals("Kiran", result.getName()),
                () -> assertEquals(85000, result.getSalary())
        );

        verify(repository).save(any(Employee.class));

        log.info("Test Completed Successfully");
    }

    @Test
    void shouldFindEmployeeUsingEqMatcher() {

        log.info("========== shouldFindEmployeeUsingEqMatcher ==========");

        Employee employee = new Employee(101, "Venkatesh", 80000);

        when(repository.findById(eq(101)))
                .thenReturn(Optional.of(employee));

        Employee result = service.getEmployee(101);

        assertNotNull(result);

        verify(repository).findById(eq(101));

        log.info("EQ Matcher Verified Successfully");
    }

    @Test
    void shouldCaptureSavedEmployee() {

        log.info("========== shouldCaptureSavedEmployee ==========");

        Employee employee = new Employee(104, "Anil", 75000);

        when(repository.save(any(Employee.class)))
                .thenReturn(employee);

        service.saveEmployee(employee);

        ArgumentCaptor<Employee> captor =
                ArgumentCaptor.forClass(Employee.class);

        verify(repository).save(captor.capture());

        Employee capturedEmployee = captor.getValue();

        assertAll(
                () -> assertEquals(104, capturedEmployee.getId()),
                () -> assertEquals("Anil", capturedEmployee.getName()),
                () -> assertEquals(75000, capturedEmployee.getSalary())
        );

        log.info("Captured Employee : {}", capturedEmployee);
    }

    @Test
    void shouldThrowExceptionWhenSaveFails() {

        log.info("========== shouldThrowExceptionWhenSaveFails ==========");

        Employee employee = new Employee(105, "Ravi", 70000);

        when(repository.save(any(Employee.class)))
                .thenThrow(new RuntimeException("Database Error"));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.saveEmployee(employee)
        );

        assertEquals("Database Error", exception.getMessage());

        verify(repository).save(any(Employee.class));

        log.info("Exception Verified Successfully");
    }

    @Test
    void shouldThrowExceptionWhenDeleteFails() {

        log.info("========== shouldThrowExceptionWhenDeleteFails ==========");

        doThrow(new RuntimeException("Delete Failed"))
                .when(repository)
                .deleteById(101);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.deleteEmployee(101)
        );

        assertEquals("Delete Failed", exception.getMessage());

        verify(repository).deleteById(101);

        log.info("Delete Exception Verified Successfully");
    }
}