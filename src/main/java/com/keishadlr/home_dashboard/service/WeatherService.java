package com.keishadlr.home_dashboard.service;

import com.keishadlr.home_dashboard.model.OpenMeteoResponse;
import com.keishadlr.home_dashboard.model.Weather;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class WeatherService {

    private final RestClient restClient;

    public WeatherService(RestClient restClient) {
        this.restClient = restClient;
    }

    public Weather getWeather() {

        OpenMeteoResponse response =
                restClient.get()
                        .uri("https://api.open-meteo.com/v1/forecast?latitude=40.7128&longitude=-74.0060&current=temperature_2m,weather_code&temperature_unit=fahrenheit")
                        .retrieve()
                        .body(OpenMeteoResponse.class);

        return new Weather(
                (int) response.getCurrent().getTemperature_2m(),
                getCondition(response.getCurrent().getWeather_code())
        );
    }

    private String getCondition(int code) {

        return switch (code) {
            case 0 -> "Clear";
            case 1, 2, 3 -> "Partly Cloudy";
            case 45, 48 -> "Fog";
            case 51, 53, 55 -> "Drizzle";
            case 61, 63, 65 -> "Rain";
            case 71, 73, 75 -> "Snow";
            case 80, 81, 82 -> "Rain Showers";
            case 95 -> "Thunderstorm";
            default -> "Unknown";
        };
    }
}