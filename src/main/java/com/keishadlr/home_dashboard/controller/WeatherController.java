package com.keishadlr.home_dashboard.controller;

import com.keishadlr.home_dashboard.model.OpenMeteoResponse;
import com.keishadlr.home_dashboard.model.Weather;
import com.keishadlr.home_dashboard.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/api/weather")
    public Weather weather() {
        return weatherService.getWeather();
    }
}