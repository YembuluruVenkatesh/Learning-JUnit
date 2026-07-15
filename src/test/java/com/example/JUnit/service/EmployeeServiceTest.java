package com.example.JUnit.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {

    EmployeeService service = new EmployeeService();

    @Test
    void shouldReturnDepartment() {
        assertEquals("IT", service.getDepartment());
    }

    @Test
    void shouldNotReturnHRDepartment() {
        assertNotEquals("HR", service.getDepartment());
    }

    @Test
    void employeeShouldBeEligibleForBonus() {
        assertTrue(service.isEligibleForBonus(70000));
    }

    @Test
    void employeeShouldNotBeEligibleForBonus() {
        assertFalse(service.isEligibleForBonus(25000));
    }

    @Test
    void departmentShouldBeNull() {
        assertNull(service.getNullDepartment());
    }

    @Test
    void employeeShouldNotBeNull() {
        assertNotNull(service.getEmployee());
    }

    @Test
    void sameObjectReference() {
        EmployeeService s1 = service;
        EmployeeService s2 = service;
        assertSame(s1, s2);
    }

    @Test
    void differentObjects() {
        EmployeeService s1 = new EmployeeService();
        EmployeeService s2 = new EmployeeService();
        assertNotSame(s1, s2);
    }

    @Test
    void employeeRatings() {
        int[] expected = {5,4,5};
        assertArrayEquals(expected, service.getRatings());
    }
}