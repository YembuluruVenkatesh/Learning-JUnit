package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.example.JUnit.repository.EmployeeRepository;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EmployeeRestApiTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    EmployeeRepository repository;

    @BeforeEach
    void cleanDatabase() {

        repository.deleteAll();
    }

    @Test
    void shouldCreateEmployee() throws Exception {

        Employee employee =
                new Employee(101,
                        "Venkatesh",
                        80000);

        mockMvc.perform(

                        post("/employees")

                                .contentType(MediaType.APPLICATION_JSON)

                                .content(objectMapper.writeValueAsString(employee))

                )

                .andExpect(status().isOk())

                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))

                .andExpect(jsonPath("$.id").value(101))

                .andExpect(jsonPath("$.name").value("Venkatesh"))

                .andExpect(jsonPath("$.salary").value(80000));

    }

    @Test
    void shouldReturnEmployeeById() throws Exception {

        repository.save(

                new Employee(101,
                        "Venkatesh",
                        80000)

        );

        mockMvc.perform(

                        get("/employees/101")

                )

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.name").value("Venkatesh"));

    }

    @Test
    void shouldReturnAllEmployees() throws Exception {

        repository.save(

                new Employee(101,
                        "Venkatesh",
                        80000));

        repository.save(

                new Employee(102,
                        "Rahul",
                        90000));

        mockMvc.perform(

                        get("/employees")

                )

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()").value(2));

    }

    @Test
    void shouldUpdateEmployee() throws Exception {

        repository.save(

                new Employee(101,
                        "Venkatesh",
                        80000));

        Employee updated =

                new Employee(

                        101,

                        "Venkatesh Kumar",

                        90000);

        mockMvc.perform(

                        put("/employees")

                                .contentType(MediaType.APPLICATION_JSON)

                                .content(objectMapper.writeValueAsString(updated))

                )

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.name")
                        .value("Venkatesh Kumar"))

                .andExpect(jsonPath("$.salary")
                        .value(90000));

    }

    @Test
    void shouldDeleteEmployee() throws Exception {

        repository.save(

                new Employee(

                        101,

                        "Venkatesh",

                        80000));

        mockMvc.perform(

                        delete("/employees/101")

                )

                .andExpect(status().isOk());

    }

}