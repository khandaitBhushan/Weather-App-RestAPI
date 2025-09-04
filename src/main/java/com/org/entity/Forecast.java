package com.org.entity;


import java.util.List;

public class Forecast{
    public List<ForeCastDay> forecastday;

    public List<ForeCastDay> getForecastday() {
        return forecastday;
    }

    public void setForecastday(List<ForeCastDay> forecastday) {
        this.forecastday = forecastday;
    }
}
