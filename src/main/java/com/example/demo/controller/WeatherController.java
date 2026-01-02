package com.example.demo.controller;

import com.example.demo.model.WeatherResponse;
import com.example.demo.service.WeatherService;
import com.example.demo.model.ForecastResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/{city}")
    public WeatherResponse getWeather(@PathVariable String city) {
        return weatherService.getCurrentWeather(city);
    }
    @GetMapping("/forecast/{city}")
public ForecastResponse getForecast(@PathVariable String city) {
    return weatherService.get5DayForecast(city);
}

}
