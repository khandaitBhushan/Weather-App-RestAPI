package com.org.entity;

public class WeatherResponse {
    private LocationT location;
    private Current current;
    private Forecast forecast;


    public WeatherResponse() {
    }

    public WeatherResponse(LocationT location, Current current, Forecast forecast) {
        this.location = location;
        this.current = current;
        this.forecast = forecast;
    }


    public WeatherResponse(LocationT location, Current current) {
        this.location = location;
        this.current = current;
    }

    public Forecast getForecast() {
        return forecast;
    }

    public void setForecast(Forecast forecast) {
        this.forecast = forecast;
    }

    public LocationT getLocation() {
        return location;
    }

    public void setLocation(LocationT location) {
        this.location = location;
    }

    public Current getCurrent() {
        return current;
    }

    public void setCurrent(Current current) {
        this.current = current;
    }

    @Override
    public String toString() {
        return "WeatherResponse{" +
                "location=" + location +
                ", current=" + current +
                '}';
    }
}