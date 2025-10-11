package com.example.weather_api;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class WeatherService {

    private final String API_KEY = "674c2edc7c7f41ef81942828250310";
    private final String BASE_URL = "http://api.weatherapi.com/v1/current.json";

    public String getWeather(String city)
    {
        System.out.println(city);
        String url = BASE_URL + "?key=" + API_KEY + "&q=" + city + "&aqi=no";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        System.out.println(response.getBody());
        return response.getBody();  // Return the weather data as a JSON string
    }


}
