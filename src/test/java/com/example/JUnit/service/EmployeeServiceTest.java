package com.example.JUnit.service;

import com.example.JUnit.model.Employee;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {

    EmployeeService service;

    @BeforeAll
    static void beforeAllTests() {

        System.out.println("=========== Starting Test Suite ===========");

    }

    @AfterAll
    static void afterAllTests() {

        System.out.println("=========== Test Suite Finished ===========");

    }

    @BeforeEach
    void setup() {

        System.out.println("Creating EmployeeService Object");

        service = new EmployeeService();

    }

    @AfterEach
    void cleanup() {

        System.out.println("Cleaning Resources");

    }

    @Test
    @DisplayName("Verify Employee Department")
    void shouldReturnDepartment() {

        System.out.println("Running shouldReturnDepartment()");

        assertEquals("IT", service.getDepartment());

    }

    @Test
    void shouldReturnBonusEligibility() {

        System.out.println("Running shouldReturnBonusEligibility()");

        assertTrue(service.isEligibleForBonus(70000));

    }

    @Test
    @Disabled("Bonus module is under development")
    void shouldCalculateBonus() {

    }

    @Test
    void shouldValidateEmployee() {

        System.out.println("Running shouldValidateEmployee()");

        Employee employee = service.getEmployee();

        assertAll(
                () -> assertEquals(101, employee.getId()),
                () -> assertEquals("Venkatesh", employee.getName()),
                () -> assertEquals(80000, employee.getSalary()),
                () -> assertNotNull(employee)
        );

    }

    

}