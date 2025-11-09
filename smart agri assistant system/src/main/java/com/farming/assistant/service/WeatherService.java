package com.farming.assistant.service;

import com.farming.assistant.dto.WeatherApiResponse;
import com.farming.assistant.entity.WeatherForecast;
import com.farming.assistant.repository.WeatherForecastRepository;
import com.farming.assistant.entity.WeatherData;
import com.farming.assistant.repository.WeatherDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherService {
    
    private final WeatherDataRepository weatherDataRepository;
    private final WeatherForecastRepository weatherForecastRepository;
    private final RestTemplate restTemplate = new RestTemplate();
    
    @Value("${weather.api.key}")
    private String apiKey;
    
    @Value("${weather.api.url}")
    private String apiUrl;
    
    public WeatherData fetchAndSaveWeatherData(String city) {
        try {
            // URL encode the city name
            String encodedCity = java.net.URLEncoder.encode(city, "UTF-8");
            String url = String.format("%s/current.json?key=%s&q=%s&aqi=no", apiUrl, apiKey, encodedCity);
            
            System.out.println("Fetching weather from URL: " + url.replace(apiKey, "***"));
            
            WeatherApiResponse response = restTemplate.getForObject(url, WeatherApiResponse.class);
            
            if (response != null && response.getCurrent() != null) {
                WeatherData weatherData = new WeatherData();
                weatherData.setTemperature(response.getCurrent().getTempC());
                weatherData.setHumidity(response.getCurrent().getHumidity());
                weatherData.setWindSpeed(response.getCurrent().getWindKph());
                weatherData.setDescription(response.getCurrent().getCondition().getText());
                weatherData.setLocation(response.getLocation() != null ? response.getLocation().getName() : city);
                weatherData.setFetchedAt(LocalDateTime.now());
                
                System.out.println("Weather data fetched successfully for: " + city);
                return weatherDataRepository.save(weatherData);
            } else {
                System.err.println("No weather data received from API for: " + city);
            }
        } catch (Exception e) {
            System.err.println("Error fetching weather data for " + city + ": " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
    
    public List<WeatherForecast> fetchAndSaveForecastData(String city) {
        try {
            String url = String.format("%s/forecast.json?key=%s&q=%s&days=7", apiUrl, apiKey, city);
            
            WeatherApiResponse response = restTemplate.getForObject(url, WeatherApiResponse.class);
            
            if (response != null && response.getForecast() != null) {
                List<WeatherForecast> forecasts = new ArrayList<>();
                
                for (WeatherApiResponse.ForecastDay forecastDay : response.getForecast().getForecastday()) {
                    WeatherForecast forecast = new WeatherForecast();
                    forecast.setLocation(city);
                    forecast.setForecastDate(LocalDate.parse(forecastDay.getDate()));
                    forecast.setMaxTemperature(forecastDay.getDay().getMaxtempC());
                    forecast.setMinTemperature(forecastDay.getDay().getMintempC());
                    forecast.setHumidity(forecastDay.getDay().getAvghumidity());
                    forecast.setRainfallMm(forecastDay.getDay().getTotalprecipMm());
                    forecast.setWindSpeed(forecastDay.getDay().getMaxwindKph());
                    forecast.setCondition(forecastDay.getDay().getCondition().getText());
                    
                    forecasts.add(forecast);
                }
                
                // Clear old forecasts for this location
                weatherForecastRepository.deleteByLocationAndForecastDateBefore(city, LocalDate.now());
                
                return weatherForecastRepository.saveAll(forecasts);
            }
        } catch (Exception e) {
            System.err.println("Error fetching forecast data: " + e.getMessage());
        }
        return new ArrayList<>();
    }
    
    private String getWeatherDescription(Integer weatherCode) {
        if (weatherCode == null) return "Unknown";
        return switch (weatherCode) {
            case 1000 -> "Clear";
            case 1100 -> "Mostly Clear";
            case 1101 -> "Partly Cloudy";
            case 1102 -> "Mostly Cloudy";
            case 1001 -> "Cloudy";
            case 2000 -> "Fog";
            case 4000 -> "Drizzle";
            case 4001 -> "Rain";
            case 4200 -> "Light Rain";
            case 4201 -> "Heavy Rain";
            case 5000 -> "Snow";
            case 5001 -> "Flurries";
            case 5100 -> "Light Snow";
            case 5101 -> "Heavy Snow";
            case 6000 -> "Freezing Drizzle";
            case 6001 -> "Freezing Rain";
            case 6200 -> "Light Freezing Rain";
            case 6201 -> "Heavy Freezing Rain";
            case 7000 -> "Ice Pellets";
            case 7101 -> "Heavy Ice Pellets";
            case 7102 -> "Light Ice Pellets";
            case 8000 -> "Thunderstorm";
            default -> "Unknown";
        };
    }
    
    public List<WeatherData> getCurrentWeatherData() {
        return weatherDataRepository.findCurrentWeatherData();
    }
    
    public List<WeatherData> getForecastData() {
        return weatherDataRepository.findForecastData();
    }
    
    public void deleteWeatherData(Long id) {
        weatherDataRepository.deleteById(id);
    }
}