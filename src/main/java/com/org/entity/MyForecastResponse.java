package com.org.entity;

import java.util.List;

public class MyForecastResponse {
    private RequiredWeatherResponse response ;
    private List<DayTemp> dayTempList;

    public RequiredWeatherResponse getResponse() {
        return response;
    }

    public void setResponse(RequiredWeatherResponse response) {
        this.response = response;
    }

    public List<DayTemp> getDayTempList() {
        return dayTempList;
    }

    public void setDayTempList(List<DayTemp> dayTempList) {
        this.dayTempList = dayTempList;
    }
}
