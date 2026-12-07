package com.keishadlr.home_dashboard;

public class weather {

    private int temperature;
    private String condition;

    public weather(int temperature, String condition) {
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
