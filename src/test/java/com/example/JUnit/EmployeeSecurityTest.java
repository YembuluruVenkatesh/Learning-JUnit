package com.example.JUnit;

import com.example.JUnit.model.Employee;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.http.MediaType;

import org.springframework.security.test.context.support.WithMockUser;

import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTest {

    @Autowired
    MockMvc mockMvc;

    @Autowired
    ObjectMapper mapper;

    @Test
    @WithMockUser(roles = "USER")
    void userShouldAccessGet() throws Exception {

        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk());

    }

    @Test
    @WithMockUser(roles = "USER")
    void userShouldNotAccessPost() throws Exception {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(employee)))

                .andExpect(status().isForbidden());

    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void adminShouldAccessPost() throws Exception {

        Employee employee =
                new Employee(101, "Venkatesh", 80000);

        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(employee)))

                .andExpect(status().isOk());

    }

    @Test
    void anonymousUserShouldReturn401() throws Exception {

        mockMvc.perform(get("/employees"))
                .andExpect(status().isUnauthorized());

    }

}