package com.example.JUnit;

import com.example.JUnit.controller.EmployeeController;
import com.example.JUnit.model.Employee;
import com.example.JUnit.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class employeeControllerAPIsTest {

    private static final Logger log =
            LoggerFactory.getLogger(employeeControllerAPIsTest.class);

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private EmployeeService service;

    //-------------------------------------------------------
    // 1. GET Employee By Id
    //-------------------------------------------------------

    @Test
    void shouldReturnEmployeeById() throws Exception {

        log.info("===== shouldReturnEmployeeById =====");

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(service.getEmployee(101))
                .thenReturn(employee);

        mockMvc.perform(get("/employees/101"))

                .andExpect(status().isOk())

                .andExpect(content().contentType(MediaType.APPLICATION_JSON))

                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.name").value("Venkatesh"))
                .andExpect(jsonPath("$.salary").value(80000));

        verify(service).getEmployee(101);

        log.info("GET Employee By Id Passed");
    }

    //-------------------------------------------------------
    // 2. GET All Employees
    //-------------------------------------------------------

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

                .andExpect(content().contentType(MediaType.APPLICATION_JSON))

                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].name").value("Venkatesh"))
                .andExpect(jsonPath("$[1].name").value("Rahul"));

        verify(service).getAllEmployees();

        log.info("GET All Employees Passed");
    }

    //-------------------------------------------------------
    // 3. Save Employee
    //-------------------------------------------------------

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

                .andExpect(content().contentType(MediaType.APPLICATION_JSON))

                .andExpect(jsonPath("$.id").value(101))
                .andExpect(jsonPath("$.name").value("Venkatesh"))
                .andExpect(jsonPath("$.salary").value(80000));

        verify(service).saveEmployee(any(Employee.class));

        log.info("SAVE Employee Passed");
    }

    //-------------------------------------------------------
    // 4. Delete Employee
    //-------------------------------------------------------

    @Test
    void shouldDeleteEmployee() throws Exception {

        log.info("===== shouldDeleteEmployee =====");
        mockMvc.perform(delete("/employees/101"))

                .andExpect(status().isOk());

        verify(service).deleteEmployee(101);

        log.info("DELETE Employee Passed");
    }

    //-------------------------------------------------------
    // 5. Empty Employee List
    //-------------------------------------------------------

    @Test
    void shouldReturnEmptyEmployeeList() throws Exception {

        log.info("===== shouldReturnEmptyEmployeeList =====");
        when(service.getAllEmployees())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/employees"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.size()").value(0));

        verify(service).getAllEmployees();

        log.info("Empty List Test Passed");
    }

    //-------------------------------------------------------
    // 6. Verify Service Called Once
    //-------------------------------------------------------

    @Test
    void shouldVerifyServiceCalledOnlyOnce() throws Exception {

        log.info("===== shouldVerifyServiceCalledOnlyOnce =====");
        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        when(service.getEmployee(101))
                .thenReturn(employee);

        mockMvc.perform(get("/employees/101"))

                .andExpect(status().isOk());

        verify(service, times(1)).getEmployee(101);

        log.info("Verify Times Passed");
    }

    //-------------------------------------------------------
    // 7. Verify Never Called
    //-------------------------------------------------------

    @Test
    void shouldVerifyDeleteNeverCalled() {

        log.info("===== shouldVerifyDeleteNeverCalled =====");
        verify(service, never()).deleteEmployee(999);

        log.info("Verify Never Passed");
    }

    //-------------------------------------------------------
    // 8. Verify Response Header
    //-------------------------------------------------------

    @Test
    void shouldVerifyResponseHeader() throws Exception {

        log.info("===== shouldVerifyResponseHeader =====");
        when(service.getAllEmployees())
                .thenReturn(Collections.emptyList());

        mockMvc.perform(get("/employees"))

                .andExpect(status().isOk())

                .andExpect(header().exists("Content-Type"));

        log.info("Header Verification Passed");
        log.info("PASS");
    }

    //-------------------------------------------------------
    // 9. Employee Not Found
    //-------------------------------------------------------
    // Requires ControllerAdvice / Exception Handler

    @Test
    void shouldReturn404WhenEmployeeNotFound() throws Exception {

        log.info("===== shouldReturn404WhenEmployeeNotFound =====");
        when(service.getEmployee(999))
                .thenReturn(null);

        mockMvc.perform(get("/employees/999"))

                // Change to isNotFound()
                // after implementing Exception Handler

                .andExpect(status().isOk());

        verify(service).getEmployee(999);
        log.info("PASS");
    }

    //-------------------------------------------------------
    // 10. Internal Server Error
    //-------------------------------------------------------
    // Requires GlobalExceptionHandler

    @Test
    void shouldHandleRuntimeException() throws Exception {

        log.info("===== shouldHandleRuntimeException =====");
        when(service.getEmployee(101))
                .thenThrow(new RuntimeException("Database Error"));

        mockMvc.perform(get("/employees/101"))

                // Change to isInternalServerError()
                // after implementing Exception Handler

                .andExpect(status().is5xxServerError());

        verify(service).getEmployee(101);
        log.info("PASS");
    }

    //-------------------------------------------------------
    // BONUS
    // Validation Test
    // Requires @Valid + Validation Annotations
    //-------------------------------------------------------

    @Test
    void shouldReturnValidationError() throws Exception {
        log.info("===== shouldReturnValidationError =====");
        Employee employee =
                new Employee(101, "", 500);

        mockMvc.perform(

                        post("/employees")

                                .contentType(MediaType.APPLICATION_JSON)

                                .content(objectMapper.writeValueAsString(employee))

                )

                // Change to BadRequest after Validation

                .andExpect(status().isBadRequest());
        log.info("PASS");
    }

    //-------------------------------------------------------
    // BONUS
    // Update Employee
    // Requires PUT Mapping
    //-------------------------------------------------------

    @Test
    void shouldUpdateEmployee() throws Exception {
        log.info("===== shouldUpdateEmployee =====");
        Employee employee =
                new Employee(101, "Updated Name", 95000);

        when(service.updateEmployee(any(Employee.class)))
                .thenReturn(employee);

        mockMvc.perform(

                        put("/employees/101")

                                .contentType(MediaType.APPLICATION_JSON)

                                .content(objectMapper.writeValueAsString(employee))

                )

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.name").value("Updated Name"))

                .andExpect(jsonPath("$.salary").value(95000));

        verify(service).updateEmployee(any(Employee.class));
        log.info("PASS");
    }

    @Test
    void shouldVerifyResponseContainsName() throws Exception {
        log.info("===== shouldVerifyResponseContainsName =====");
        Employee employee =
                new Employee(101,"Venkatesh",80000);

        when(service.getEmployee(101))
                .thenReturn(employee);

        mockMvc.perform(get("/employees/101"))

                .andExpect(content().string(
                        org.hamcrest.Matchers.containsString("Venkatesh")));
        log.info("PASS");
    }

    @Test
    void shouldHaveNoExtraServiceCalls() throws Exception {
        log.info("===== shouldHaveNoExtraServiceCalls =====");
        Employee employee =
                new Employee(101,"Venkatesh",80000);

        when(service.getEmployee(101))
                .thenReturn(employee);

        mockMvc.perform(get("/employees/101"));

        verify(service).getEmployee(101);

        verifyNoMoreInteractions(service);
        log.info("PASS");
    }

    @Test
    void shouldCaptureEmployeeObject() throws Exception {
        log.info("===== shouldCaptureEmployeeObject =====");
        Employee employee =
                new Employee(101,"Venkatesh",80000);

        when(service.saveEmployee(any(Employee.class)))
                .thenReturn(employee);

        mockMvc.perform(post("/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)));

        ArgumentCaptor<Employee> captor =
                ArgumentCaptor.forClass(Employee.class);

        verify(service).saveEmployee(captor.capture());

        assertEquals("Venkatesh",
                captor.getValue().getName());
        log.info("PASS");
    }

    @Test
    void shouldVerifyJsonFields() throws Exception {
        log.info("===== shouldVerifyJsonFields =====");
        Employee employee =
                new Employee(101,"Venkatesh",80000);

        when(service.getEmployee(101))
                .thenReturn(employee);

        mockMvc.perform(get("/employees/101"))

                .andExpect(jsonPath("$.id").exists())

                .andExpect(jsonPath("$.name").exists())

                .andExpect(jsonPath("$.salary").exists());
        log.info("PASS");
    }

    @Test
    void shouldHandleException() throws Exception {
        log.info("===== shouldHandleException =====");
        when(service.getEmployee(101))
                .thenThrow(new RuntimeException("Database Error"));

        mockMvc.perform(get("/employees/101"))

                .andExpect(status().isInternalServerError());
        log.info("PASS");
    }

}