package com.adaptivelearning.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ComponentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getComponents_returnsSchemaCompliantResponse() throws Exception {
        mockMvc.perform(get("/api/components"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.totalCount", greaterThan(0)))
            .andExpect(jsonPath("$.items", hasSize(greaterThan(0))))
            .andExpect(jsonPath("$.items[0].id").exists())
            .andExpect(jsonPath("$.items[0].title").exists())
            .andExpect(jsonPath("$.items[0].shortDescription").exists())
            .andExpect(jsonPath("$.items[0].type", anyOf(is("unit"), is("assessment"))))
            .andExpect(jsonPath("$.items[0].approximateDurationMinutes").isNumber());
    }
}
