package com.example.JUnit;

import com.example.JUnit.controller.EmployeeController;
import com.example.JUnit.model.Employee;

import com.example.JUnit.service.EmployeeService;
import org.junit.jupiter.api.Test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    private static final Logger log =
            LoggerFactory.getLogger(EmployeeControllerTest.class);

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService service;
    @Autowired
    private ObjectMapper objectMapper;


    @Test
    void shouldReturnEmployeeById() throws Exception {
        log.info("===== shouldReturnEmployeeById =====");
        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(service.getEmployee(101))
                .thenReturn(employee);

        mockMvc.perform(get("/employees/101"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(101))

                .andExpect(jsonPath("$.name")
                        .value("Venkatesh"))

                .andExpect(jsonPath("$.salary")
                        .value(80000));
        log.info("PASS");

    }

    @Test
    void shouldReturnAllEmployees() throws Exception {
        log.info("===== shouldReturnAllEmployees =====");
        List<Employee> employees = List.of(

                new Employee(101, "Venkatesh", 80000),

                new Employee(102, "Rahul", 90000)

        );

        when(service.getAllEmployees())
                .thenReturn(employees);

        mockMvc.perform(get("/employees"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.size()").value(2))

                .andExpect(jsonPath("$[0].name")
                        .value("Venkatesh"))

                .andExpect(jsonPath("$[1].name")
                        .value("Rahul"));
        log.info("PASS");

    }

    @Test
    void shouldSaveEmployee() throws Exception {
        log.info("===== shouldSaveEmployee =====");
        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(service.saveEmployee(any(Employee.class)))
                .thenReturn(employee);

        mockMvc.perform(

                        post("/employees")

                                .contentType(MediaType.APPLICATION_JSON)

                                .content(objectMapper.writeValueAsString(employee))

                )

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.id").value(101))

                .andExpect(jsonPath("$.name").value("Venkatesh"))

                .andExpect(jsonPath("$.salary").value(80000));

        verify(service).saveEmployee(any(Employee.class));
        log.info("PASS");

    }
    @Test
    void shouldDeleteEmployee() throws Exception {

        log.info("========== shouldDeleteEmployee ==========");

        mockMvc.perform(delete("/employees/101"))

                .andExpect(status().isOk());

        verify(service).deleteEmployee(101);

        log.info("DELETE Employee Test Passed");
    }


}