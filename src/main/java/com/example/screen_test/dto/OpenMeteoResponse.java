package com.example.screen_test.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OpenMeteoResponse {

    private Hourly hourly;

    @Getter
    @Setter
    public static class Hourly {

        @JsonProperty("temperature_2m")
        private List<Double> temperature_2m;

        @JsonProperty("relative_humidity_2m")
        private List<Double> relative_humidity_2m;

        @JsonProperty("wind_speed_10m")
        private List<Double> wind_speed_10m;
    }
}