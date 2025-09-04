package com.org.service;

import com.org.entity.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;


@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiURL;

    @Value("${weather.api.forecast.url}")
    private String forecastURL;

    private RestTemplate template = new RestTemplate();

    public RequiredWeatherResponse getResponse(String city){
        String rootURL = apiURL+"?key="+apiKey+"&q="+city;
        WeatherResponse response = template.getForObject(rootURL,WeatherResponse.class);

        RequiredWeatherResponse requiredResponse = new RequiredWeatherResponse();

        requiredResponse.setCountry(response.getLocation().getCountry());
        requiredResponse.setIcon(response.getCurrent().condition.getIcon());
        requiredResponse.setName(response.getLocation().getName());
        requiredResponse.setRegion(response.getLocation().getRegion());
        requiredResponse.setText(response.getCurrent().getCondition().getText());
        requiredResponse.setTemp_c(response.getCurrent().getTemp_c());
        requiredResponse.setTemp_f(response.getCurrent().getTemp_f());

        return requiredResponse;
    }


    public MyForecastResponse getForecasting(String city, int days){
        RequiredWeatherResponse response = getResponse(city);
        MyForecastResponse forecastResponse = new MyForecastResponse();
        forecastResponse.setResponse(response);

        String rootURL = forecastURL+"?key="+apiKey+"&q="+city+"&days="+days;
        WeatherResponse weatherResponse = template.getForObject(rootURL,WeatherResponse.class);
        List<DayTemp> dayTempList = getDayTemps(weatherResponse);
        forecastResponse.setDayTempList(dayTempList);
        return forecastResponse;
    }

    private static List<DayTemp> getDayTemps(WeatherResponse weatherResponse) {
        Forecast forecast = weatherResponse.getForecast();
        List<DayTemp> dayTempList = new ArrayList<>();
        for(ForeCastDay foreCastDay : forecast.getForecastday()){
            DayTemp dayTemp = new DayTemp();
            dayTemp.setAvgTemp(foreCastDay.getDay().avgtemp_c);
            dayTemp.setDate(foreCastDay.getDate());
            dayTemp.setMaxTemp(foreCastDay.getDay().maxtemp_c);
            dayTemp.setMinTemp(foreCastDay.getDay().maxtemp_c);
            dayTempList.add(dayTemp);
        }
        return dayTempList;
    }
}
