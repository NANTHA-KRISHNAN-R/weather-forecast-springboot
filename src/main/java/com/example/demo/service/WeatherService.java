package com.example.demo.service;

import com.example.demo.model.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.example.demo.model.ForecastResponse;


@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponse getCurrentWeather(String city) {
        String url = apiUrl + "/weather?q=" + city + "&units=metric&appid=" + apiKey;
        return restTemplate.getForObject(url, WeatherResponse.class);
    }
    public ForecastResponse get5DayForecast(String city) {
    String url = apiUrl + "/forecast?q=" + city + "&units=metric&appid=" + apiKey;
    return restTemplate.getForObject(url, ForecastResponse.class);
}

}
