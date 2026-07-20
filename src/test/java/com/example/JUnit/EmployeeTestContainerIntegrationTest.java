package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Testcontainers
@ActiveProfiles("test")
class EmployeeTestContainerIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:16")

                    .withDatabaseName("employee_db")

                    .withUsername("postgres")

                    .withPassword("postgres");

    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry registry) {

        registry.add("spring.datasource.url",
                postgres::getJdbcUrl);

        registry.add("spring.datasource.username",
                postgres::getUsername);

        registry.add("spring.datasource.password",
                postgres::getPassword);

        registry.add("spring.datasource.driver-class-name",
                postgres::getDriverClassName);

    }

    @Autowired
    EmployeeRepository repository;

    @Test
    void shouldSaveEmployee() {

        Employee employee =
                new Employee(101,
                        "Venkatesh",
                        80000);

        Employee saved =
                repository.save(employee);

        assertNotNull(saved);

        assertEquals(101,
                saved.getId());

    }

}