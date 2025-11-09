package com.farming.assistant.controller;

import com.farming.assistant.entity.WeatherData;
import com.farming.assistant.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {
    
    private final WeatherService weatherService;
    
    @GetMapping
    public String weatherPage(Model model) {
        model.addAttribute("currentWeather", weatherService.getCurrentWeatherData());
        model.addAttribute("forecast", weatherService.getForecastData());
        return "weather";
    }
    
    @PostMapping("/fetch")
    public String fetchWeather(@RequestParam String city, Model model) {
        WeatherData result = weatherService.fetchAndSaveWeatherData(city);
        if (result == null) {
            model.addAttribute("error", "Failed to fetch weather data for " + city + ". Please check the city name and try again.");
        } else {
            model.addAttribute("success", "Weather data fetched successfully for " + city);
        }
        model.addAttribute("currentWeather", weatherService.getCurrentWeatherData());
        model.addAttribute("forecast", weatherService.getForecastData());
        return "weather";
    }
    
    @PostMapping("/delete/{id}")
    public String deleteWeatherData(@PathVariable Long id) {
        weatherService.deleteWeatherData(id);
        return "redirect:/weather";
    }
}