package com.example.screen_test.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder
public class ForecastResponse {
    private double maxTemperature;
    private double maxHumidity;
    private double maxWindSpeed;
    private String message;
}
