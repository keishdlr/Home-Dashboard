package com.keishadlr.home_dashboard.model;

public class Weather {

    private int temperature;
    private String condition;

    public Weather(int temperature, String condition) {
        this.temperature = temperature;
        this.condition = condition;
    }

    public int getTemperature() {
        return temperature;
    }

    public String getCondition() {
        return condition;
    }
}
