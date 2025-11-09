package com.farming.assistant.service;

import com.farming.assistant.entity.WeatherData;
import com.farming.assistant.repository.WeatherDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@Profile("mock")
@RequiredArgsConstructor
public class MockWeatherService {
    
    private final WeatherDataRepository weatherDataRepository;
    private final Random random = new Random();
    
    public WeatherData fetchAndSaveWeatherData(String city) {
        // Generate mock weather data
        WeatherData weatherData = new WeatherData();
        weatherData.setTemperature(20.0 + random.nextDouble() * 15); // 20-35°C
        weatherData.setHumidity(40.0 + random.nextDouble() * 40); // 40-80%
        weatherData.setWindSpeed(5.0 + random.nextDouble() * 15); // 5-20 km/h
        weatherData.setDescription(getRandomCondition());
        weatherData.setLocation(city);
        weatherData.setFetchedAt(LocalDateTime.now());
        
        return weatherDataRepository.save(weatherData);
    }
    
    private String getRandomCondition() {
        String[] conditions = {"Sunny", "Partly Cloudy", "Cloudy", "Light Rain", "Clear"};
        return conditions[random.nextInt(conditions.length)];
    }
    
    public List<WeatherData> getCurrentWeatherData() {
        return weatherDataRepository.findCurrentWeatherData();
    }
    
    public List<WeatherData> getForecastData() {
        return weatherDataRepository.findForecastData();
    }
}