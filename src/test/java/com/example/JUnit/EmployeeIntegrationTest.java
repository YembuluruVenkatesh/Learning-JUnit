package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeIntegrationTest {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeIntegrationTest.class);

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private EmployeeRepository repository;

    @BeforeEach
    void setup() {

        repository.deleteAll();

        log.info("====================================");
        log.info("Database Cleaned");
        log.info("====================================");
    }

    @Test
    void shouldSaveEmployee() throws Exception {

        log.info("========== shouldSaveEmployee ==========");

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(employee)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.name").value("Venkatesh"))
                .andExpect(jsonPath("$.salary").value(80000));

        Assertions.assertEquals(1, repository.count());

        log.info("Employee Saved Successfully");
    }

    @Test
    void shouldReturnEmployeeById() throws Exception {

        log.info("========== shouldReturnEmployeeById ==========");

        repository.save(new Employee(101, "Venkatesh", 80000));

        mockMvc.perform(get("/employees/101"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.name").value("Venkatesh"))
                .andExpect(jsonPath("$.salary").value(80000));

        log.info("Employee Retrieved Successfully");
    }

    @Test
    void shouldReturnAllEmployees() throws Exception {

        log.info("========== shouldReturnAllEmployees ==========");

        repository.save(new Employee(101, "Venkatesh", 80000));
        repository.save(new Employee(102, "Rahul", 90000));

        mockMvc.perform(get("/employees"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Venkatesh"))
                .andExpect(jsonPath("$[1].name").value("Rahul"));

        log.info("All Employees Retrieved Successfully");
    }

    @Test
    void shouldUpdateEmployee() throws Exception {

        log.info("========== shouldUpdateEmployee ==========");

        repository.save(new Employee(101, "Venkatesh", 80000));

        Employee updatedEmployee =
                new Employee(101, "Venkatesh Kumar", 90000);

        mockMvc.perform(put("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedEmployee)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.name").value("Venkatesh Kumar"))
                .andExpect(jsonPath("$.salary").value(90000));

        Employee employee = repository.findById(101).orElseThrow();

        Assertions.assertEquals("Venkatesh Kumar", employee.getName());
        Assertions.assertEquals(90000, employee.getSalary());

        log.info("Employee Updated Successfully");
    }

    @Test
    void shouldDeleteEmployee() throws Exception {

        log.info("========== shouldDeleteEmployee ==========");

        repository.save(new Employee(101, "Venkatesh", 80000));

        mockMvc.perform(delete("/employees/101"))

                .andExpect(status().isOk());

        boolean exists = repository.findById(101).isPresent();

        Assertions.assertFalse(exists);

        log.info("Employee Deleted Successfully");
    }

}