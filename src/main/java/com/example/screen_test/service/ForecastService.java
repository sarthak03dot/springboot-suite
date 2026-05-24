package com.example.screen_test.service;

import com.example.screen_test.dto.ForecastRequest;
import com.example.screen_test.dto.ForecastResponse;
import com.example.screen_test.dto.OpenMeteoResponse;
import com.example.screen_test.entity.ForecastRecord;
import com.example.screen_test.exception.UpstreamApiException;
import com.example.screen_test.repository.ForecastRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.Collections;

@Service
public class ForecastService {

    private final ForecastRepository forecastRepository;
    private final RestTemplate restTemplate;

    @Value("${weather.api.url}")
    private String weatherApiUrl;

    public ForecastService(ForecastRepository forecastRepository,
                           RestTemplate restTemplate) {
        this.forecastRepository = forecastRepository;
        this.restTemplate = restTemplate;
    }

    public ForecastResponse fetchForecast(ForecastRequest request) {

        try {
            OpenMeteoResponse apiResponse =
                    restTemplate.getForObject(weatherApiUrl, OpenMeteoResponse.class);

            if (apiResponse == null || apiResponse.getHourly() == null) {
                throw new UpstreamApiException("Connection to the upstream is unreachable");
            }

            Double maxTemp = request.getAddTemprature()
                    ? Collections.max(apiResponse.getHourly().getTemperature_2m())
                    : 0.0;

            Double maxHumidity = request.getAddHumidity()
                    ? Collections.max(apiResponse.getHourly().getRelative_humidity_2m())
                    : 0.0;

            Double maxWind = request.getAddWindSpeed()
                    ? Collections.max(apiResponse.getHourly().getWind_speed_10m())
                    : 0.0;

            ForecastRecord record = ForecastRecord.builder()
                    .forecastDate(LocalDate.now())
                    .maxTemperature(maxTemp)
                    .maxHumidity(maxHumidity)
                    .maxWindSpeed(maxWind)
                    .build();

            forecastRepository.save(record);

            return ForecastResponse.builder()
                    .maxTemperature(maxTemp)
                    .maxHumidity(maxHumidity)
                    .maxWindSpeed(maxWind)
                    .message("Forecast saved successfully")
                    .build();

        } catch (ResourceAccessException ex) {
            throw new UpstreamApiException("Connection to the upstream is unreachable");
        }
    }
}