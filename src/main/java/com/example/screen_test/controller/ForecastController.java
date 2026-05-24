package com.example.screen_test.controller;

import com.example.screen_test.dto.ForecastRequest;
import com.example.screen_test.dto.ForecastResponse;
import com.example.screen_test.service.ForecastService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ForecastController {

    private final ForecastService forecastService;

    public ForecastController(ForecastService forecastService) {
        this.forecastService = forecastService;
    }

    @PostMapping("/forcast")
    public ResponseEntity<ForecastResponse> getForecast(
            @Valid @RequestBody ForecastRequest request
    ) {
        return ResponseEntity.ok(forecastService.fetchForecast(request));
    }
}