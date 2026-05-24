package com.example.screen_test.integration;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ForecastIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldCompleteEndToEndForecastFlow() throws Exception {

        String requestBody = """
                {
                    "addTemprature": true,
                    "addHumidity": true,
                    "addWindSpeed": true
                }
                """;

        mockMvc.perform(post("/api/v1/forcast")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.maxTemperature").exists())
                .andExpect(jsonPath("$.maxHumidity").exists())
                .andExpect(jsonPath("$.maxWindSpeed").exists())
                .andExpect(jsonPath("$.message").value("Forecast saved successfully"));
    }

    @Test
    void shouldReturnBadRequestForInvalidRequest() throws Exception {

        String invalidRequest = """
                {
                    "addTemprature": true
                }
                """;

        mockMvc.perform(post("/api/v1/forcast")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }
}