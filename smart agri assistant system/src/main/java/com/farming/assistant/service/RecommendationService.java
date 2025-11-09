package com.farming.assistant.service;

import com.farming.assistant.entity.SensorData;
import com.farming.assistant.entity.WeatherData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecommendationService {
    
    private final SensorDataService sensorDataService;
    private final WeatherService weatherService;
    
    public List<String> generateIrrigationRecommendations() {
        List<String> recommendations = new ArrayList<>();
        List<SensorData> latestData = sensorDataService.getLatestData();
        
        if (!latestData.isEmpty()) {
            SensorData latest = latestData.get(0);
            if (latest.getSoilMoisture() != null && latest.getSoilMoisture() < 30) {
                recommendations.add("Soil moisture is low (" + latest.getSoilMoisture() + "%). Consider irrigation.");
            }
            if (latest.getSoilTemperature() != null && latest.getSoilTemperature() > 35) {
                recommendations.add("Soil temperature is high (" + latest.getSoilTemperature() + "°C). Increase irrigation frequency.");
            }
        }
        
        return recommendations;
    }
    
    public List<String> generateFertilizerRecommendations() {
        List<String> recommendations = new ArrayList<>();
        List<SensorData> latestData = sensorDataService.getLatestData();
        
        if (!latestData.isEmpty()) {
            recommendations.add("Based on current soil conditions, consider nitrogen-rich fertilizer application.");
            recommendations.add("Monitor soil pH levels for optimal nutrient absorption.");
        }
        
        return recommendations;
    }
    
    public List<String> generateCropGrowthPredictions() {
        List<String> predictions = new ArrayList<>();
        List<WeatherData> weatherData = weatherService.getCurrentWeatherData();
        
        if (!weatherData.isEmpty()) {
            WeatherData current = weatherData.get(0);
            if (current.getTemperature() != null && current.getTemperature() > 25) {
                predictions.add("Favorable temperature for crop growth. Expected growth rate: Normal to High.");
            }
        }
        
        return predictions;
    }
}