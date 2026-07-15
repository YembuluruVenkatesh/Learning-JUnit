package com.example.JUnit.service;

import com.example.JUnit.model.Employee;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.RepetitionInfo;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeServiceTest {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeServiceTest.class);

    private EmployeeService service;

    // =========================
    // Test Lifecycle Methods
    // =========================
/*
    @BeforeAll
    static void beforeAllTests() {

        Logger log = LoggerFactory.getLogger(EmployeeServiceTest.class);
        log.info("=========== Starting EmployeeService Test Suite ===========");

    }

    @AfterAll
    static void afterAllTests() {

        Logger log = LoggerFactory.getLogger(EmployeeServiceTest.class);
        log.info("=========== EmployeeService Test Suite Finished ===========");

    }

    @BeforeEach
    void setup() {

        log.info("Creating EmployeeService Object...");

        service = new EmployeeService();

    }

    @AfterEach
    void cleanup() {

        log.info("Cleaning Test Resources...");

    }

    // =========================
    // Basic Assertion Tests
    // =========================

    @Test
    @DisplayName("Verify Employee Department")
    void shouldReturnDepartment() {

        log.info("Running Test : shouldReturnDepartment()");

        assertEquals("IT", service.getDepartment());

    }

    @Test
    @DisplayName("Verify Employee Bonus Eligibility")
    void shouldReturnBonusEligibility() {

        log.info("Running Test : shouldReturnBonusEligibility()");

        assertTrue(service.isEligibleForBonus(70000));

    }

    @Test
    @Disabled("Bonus module is under development")
    @DisplayName("Disabled Bonus Test")
    void shouldCalculateBonus() {

        log.info("This test should never execute.");

    }

    @Test
    @DisplayName("Validate Employee Object")
    void shouldValidateEmployee() {

        log.info("Running Test : shouldValidateEmployee()");

        Employee employee = service.getEmployee();

        assertAll(

                () -> assertEquals(101, employee.getId()),

                () -> assertEquals("Venkatesh", employee.getName()),

                () -> assertEquals(80000, employee.getSalary()),

                () -> assertNotNull(employee)

        );

    }

    // =========================
    // Parameterized Tests
    // =========================

    @ParameterizedTest(name = "Salary = {0}")
    @ValueSource(ints = {50000, 60000, 70000})
    void shouldBeEligibleForBonus(int salary) {

        log.info("Checking Bonus Eligibility for Salary : {}", salary);

        assertTrue(service.isEligibleForBonus(salary));

    }

    @ParameterizedTest
    @NullSource
    void shouldThrowExceptionForNullName(String name) {

        log.info("Checking Null Employee Name");

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.validateEmployeeName(name)
                );

        log.info("Exception Message : {}", exception.getMessage());

    }

    @ParameterizedTest
    @EmptySource
    void shouldThrowExceptionForEmptyName(String name) {

        log.info("Checking Empty Employee Name");

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.validateEmployeeName(name)
                );

        log.info("Exception Message : {}", exception.getMessage());

    }

    @ParameterizedTest(name = "{0} -> {1}")
    @CsvSource({
            "DEV,Developer",
            "QA,Tester",
            "BA,Business Analyst"
    })
    void shouldReturnRole(String code, String expectedRole) {

        log.info("Role Code : {} | Expected Role : {}", code, expectedRole);

        assertEquals(
                expectedRole,
                service.getRole(code)
        );

    }

    static List<String> roleCodes() {

        return List.of(
                "DEV",
                "QA",
                "BA"
        );

    }

    @ParameterizedTest
    @MethodSource("roleCodes")
    void shouldNotReturnUnknownRole(String code) {

        log.info("Checking MethodSource with Role Code : {}", code);

        assertNotEquals(
                "Unknown",
                service.getRole(code)
        );

    }

    // =========================
    // Exception Tests
    // =========================

    @Test
    @DisplayName("Validate Exception Message")
    void shouldValidateExceptionMessage() {

        log.info("Validating Exception Message");

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> service.validateEmployeeName(null)
                );

        assertEquals(
                "Name cannot be null",
                exception.getMessage()
        );

    }

    @Test
    @DisplayName("Validate No Exception")
    void shouldNotThrowException() {

        log.info("Checking assertDoesNotThrow()");

        assertDoesNotThrow(
                () -> service.validateEmployeeName("Venkatesh")
        );

    }

    // =========================
    // Timeout Test
    // =========================

    @Test
    @DisplayName("Validate Execution Timeout")
    void shouldExecuteWithinTwoSeconds() {

        log.info("Checking Execution Timeout");

        assertTimeout(
                Duration.ofSeconds(2),
                () -> Thread.sleep(1000)
        );

    }

    // =========================
    // Repeated Test
    // =========================

    @RepeatedTest(3)
    @DisplayName("Repeated Execution")
    void shouldRunThreeTimes(RepetitionInfo repetitionInfo) {

        log.info(
                "Repeated Test Execution : {} of {}",
                repetitionInfo.getCurrentRepetition(),
                repetitionInfo.getTotalRepetitions()
        );

    }*/

}