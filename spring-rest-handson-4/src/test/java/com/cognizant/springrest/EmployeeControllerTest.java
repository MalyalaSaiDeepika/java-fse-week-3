package com.cognizant.springrest;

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
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAllEmployees() throws Exception {
        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk());
    }

    @Test
public void testAddEmployee() throws Exception {

    String json = """
    {
      "id": 10,
      "name": "Test User",
      "salary": 50000,
      "permanent": true,
      "dateOfBirth": "2000-01-01",
      "department": {"id":1,"name":"IT"},
      "skills":[]
    }
    """;

    mockMvc.perform(post("/employees")
            .contentType(MediaType.APPLICATION_JSON)
            .content(json))
            .andExpect(status().isOk());
}

    @Test
    public void testValidationError() throws Exception {

        String json = """
        {
          "id": null,
          "name": "",
          "salary": -10
        }
        """;

        mockMvc.perform(post("/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest());
    }
}