package com.cognizant.springrest;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class CountryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testHello() throws Exception {
        mockMvc.perform(get("/hello"))
                .andExpect(status().isOk());
    }

    @Test
    public void testGetAllCountries() throws Exception {
        mockMvc.perform(get("/countries"))
                .andExpect(status().isOk());
    }

    @Test
    public void testGetCountry() throws Exception {
        mockMvc.perform(get("/countries/IN"))
                .andExpect(status().isOk());
    }

    @Test
    public void testCountryNotFound() throws Exception {
        mockMvc.perform(get("/countries/XX"))
                .andExpect(status().isNotFound());
    }
}