package com.example.weather_api;

import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.json.JSONObject;

import java.time.LocalDateTime;

@Controller
public class HomeController {

    @Autowired
    private WeatherService weatherService;


    @GetMapping("/")
    public String home(
        @RequestParam(name="city", required=false, defaultValue="Pune") String city,
        Model model) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        model.addAttribute("currentTime", now.format(formatter));

        // You can change this to any city you want
        String rawWeather = weatherService.getWeather(city);
        String DisplayWeather = "Weather Info Not Available"; // Process the rawWeather as needed

        //parse json (using org.json)
        try
        {
            JSONObject obj = new JSONObject(rawWeather);
            JSONObject main = obj.getJSONObject("current");

            String temp = main.get("temp_c").toString();
            JSONObject condition = main.getJSONObject("condition");
            String desc = condition.get("text").toString();
            DisplayWeather = "Temperature: " + temp + "°C, Description: " + desc;

        }catch(Exception e)
        {
            DisplayWeather = "Error fetching weather data";
        }
        model.addAttribute("weather", DisplayWeather);
        model.addAttribute("message", "Welcome to the Weather API!");
        return "index"; // This refers to a Thymeleaf template named "index.html"
    }

}
