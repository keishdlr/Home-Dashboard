package com.keishadlr.home_dashboard;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

@RestController
public class WeatherController {

    private final RestClient restClient;

    public WeatherController(RestClient restClient) {
        this.restClient = restClient;
    }

    //Helper method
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

    @GetMapping("/api/weather")
    public Weather weather() {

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
}