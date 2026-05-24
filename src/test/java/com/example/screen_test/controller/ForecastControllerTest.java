package com.example.screen_test.controller;

import com.example.screen_test.dto.ForecastRequest;
import com.example.screen_test.dto.ForecastResponse;
import com.example.screen_test.service.ForecastService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ForecastController.class)
class ForecastControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ForecastService forecastService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnForecastSuccessfully() throws Exception {

        ForecastRequest request = new ForecastRequest();
        request.setAddTemprature(true);
        request.setAddHumidity(true);
        request.setAddWindSpeed(true);

        ForecastResponse response = ForecastResponse.builder()
                .maxTemperature(31.7)
                .maxHumidity(89.0)
                .maxWindSpeed(15.6)
                .message("Forecast saved successfully")
                .build();

        Mockito.when(forecastService.fetchForecast(any(ForecastRequest.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/v1/forcast")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.maxTemperature").value(31.7))
                .andExpect(jsonPath("$.maxHumidity").value(89.0))
                .andExpect(jsonPath("$.maxWindSpeed").value(15.6))
                .andExpect(jsonPath("$.message").value("Forecast saved successfully"));
    }

    @Test
    void shouldReturnBadRequestWhenFieldMissing() throws Exception {

        String invalidRequest = """
                {
                    "addTemprature": true,
                    "addHumidity": true
                }
                """;

        mockMvc.perform(post("/api/v1/forcast")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequest))
                .andExpect(status().isBadRequest());
    }
}