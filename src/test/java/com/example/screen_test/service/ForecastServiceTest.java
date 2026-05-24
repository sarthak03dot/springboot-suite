package com.example.screen_test.service;

import com.example.screen_test.dto.ForecastRequest;
import com.example.screen_test.dto.ForecastResponse;
import com.example.screen_test.dto.OpenMeteoResponse;
import com.example.screen_test.exception.UpstreamApiException;
import com.example.screen_test.repository.ForecastRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

class ForecastServiceTest {

    @Mock
    private ForecastRepository forecastRepository;

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ForecastService forecastService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        ReflectionTestUtils.setField(
                forecastService,
                "weatherApiUrl",
                "https://dummy-url.com"
        );
    }

    @Test
    void shouldFetchForecastSuccessfully() {

        ForecastRequest request = new ForecastRequest();
        request.setAddTemprature(true);
        request.setAddHumidity(true);
        request.setAddWindSpeed(true);

        OpenMeteoResponse.Hourly hourly = new OpenMeteoResponse.Hourly();
        hourly.setTemperature_2m(Arrays.asList(20.5, 31.7, 18.2));
        hourly.setRelative_humidity_2m(Arrays.asList(50.0, 89.0, 60.0));
        hourly.setWind_speed_10m(Arrays.asList(5.0, 15.6, 10.0));

        OpenMeteoResponse response = new OpenMeteoResponse();
        response.setHourly(hourly);

        when(restTemplate.getForObject(anyString(), eq(OpenMeteoResponse.class)))
                .thenReturn(response);

        ForecastResponse result = forecastService.fetchForecast(request);

        assertNotNull(result);
        assertEquals(31.7, result.getMaxTemperature());
        assertEquals(89.0, result.getMaxHumidity());
        assertEquals(15.6, result.getMaxWindSpeed());
        assertEquals("Forecast saved successfully", result.getMessage());

        verify(forecastRepository, times(1)).save(any());
    }

    @Test
    void shouldThrowUpstreamExceptionWhenApiUnavailable() {

        ForecastRequest request = new ForecastRequest();
        request.setAddTemprature(true);
        request.setAddHumidity(true);
        request.setAddWindSpeed(true);

        when(restTemplate.getForObject(anyString(), eq(OpenMeteoResponse.class)))
                .thenThrow(new ResourceAccessException("API down"));

        assertThrows(
                UpstreamApiException.class,
                () -> forecastService.fetchForecast(request)
        );
    }
}