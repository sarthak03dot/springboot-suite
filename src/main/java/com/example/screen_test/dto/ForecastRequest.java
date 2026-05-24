package com.example.screen_test.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ForecastRequest {

    @NotNull
    private Boolean addTemprature;

    @NotNull
    private Boolean addHumidity;

    @NotNull
    private Boolean addWindSpeed;
}