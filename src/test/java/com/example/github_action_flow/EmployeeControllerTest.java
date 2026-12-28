package com.example.github_action_flow;



import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private EmployeeController employeeController;


    @BeforeEach
    void setUp() {
        employeeController.resetEmployees();
    }

    // TEST 1: GET ALL EMPLOYEES
    @Test
    void testGetAllEmployees() throws Exception {

        mockMvc.perform(get("/api/employees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(3))
                .andExpect(jsonPath("$[0].name").value("Ravi"));
    }

    // TEST 2: GET EMPLOYEE BY ID
    @Test
    void testGetEmployeeById() throws Exception {


            mockMvc.perform(get("/api/employees/101"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(101))
                    .andExpect(jsonPath("$.name").value("Ravi"))
                    .andExpect(jsonPath("$.salary").value(50000));
        }

    // TEST 3: CREATE EMPLOYEE
    @Test
    void testCreateEmployee() throws Exception {

        Employee employee =
                new Employee(104L, "Srinivas", 80000);

        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(104L))
                .andExpect(jsonPath("$.name").value("Srinivas"));
    }

    // TEST 4: UPDATE EMPLOYEE
    @Test
    void testUpdateEmployee() throws Exception {

        Employee employee =
                new Employee(101L, "Ravi Updated", 90000);

        mockMvc.perform(put("/api/employees/101")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(employee)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ravi Updated"))
                .andExpect(jsonPath("$.salary").value(90000));
    }

    // TEST 5: DELETE EMPLOYEE
    @Test
    void testDeleteEmployee() throws Exception {

        mockMvc.perform(delete("/api/employees/101"))
                .andExpect(status().isOk())
                .andExpect(content().string(
                        "Employee deleted successfully"
                ));
    }
}