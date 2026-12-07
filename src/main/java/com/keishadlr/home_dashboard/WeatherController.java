package com.keishadlr.home_dashboard;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WeatherController {

    @GetMapping("/api/weather")
    public weather weather() {
        return new weather(72, "Sunny");
    }

}
