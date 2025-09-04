package com.org.controller;

import com.org.entity.MyForecastResponse;
import com.org.entity.RequiredWeatherResponse;
import com.org.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin("*")
public class WeatherController {

    @Autowired
    private WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    @GetMapping("/{city}")
    public RequiredWeatherResponse getWeatherResponse(@PathVariable String city){
        System.out.println("\n CITY ONLY CALL....");
        return service.getResponse(city);
    }

    @GetMapping("/forecast")
    public MyForecastResponse getForeCast(@RequestParam String city, @RequestParam int days){
        return service.getForecasting(city,days);
    }

}
