package com.farming.assistant.service;

import com.farming.assistant.entity.CropCondition;
import com.farming.assistant.entity.SoilData;
import com.farming.assistant.entity.WeatherData;
import com.farming.assistant.repository.CropConditionRepository;
import com.farming.assistant.repository.SoilDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CropRecommendationService {
    
    private final CropConditionRepository cropConditionRepository;
    private final SoilDataRepository soilDataRepository;
    private final WeatherService weatherService;
    
    public List<CropCondition> getRecommendedCrops() {
        // Get latest soil data
        Optional<SoilData> latestSoil = soilDataRepository.findTopByOrderByRecordedAtDesc();
        if (latestSoil.isEmpty()) {
            return List.of();
        }
        
        // Get current weather data
        List<WeatherData> currentWeather = weatherService.getCurrentWeatherData();
        if (currentWeather.isEmpty()) {
            return List.of();
        }
        
        SoilData soil = latestSoil.get();
        WeatherData weather = currentWeather.get(0);
        
        // Estimate rainfall (you might want to get this from forecast data)
        Double estimatedRainfall = 50.0; // Default value, should be calculated from forecast
        
        return cropConditionRepository.findSuitableCrops(
            weather.getTemperature(),
            weather.getHumidity(),
            soil.getPhLevel(),
            soil.getSoilType(),
            estimatedRainfall
        );
    }
    
    public List<CropCondition> getRecommendedCrops(Double temperature, Double humidity, 
                                                  Double ph, String soilType, Double rainfall) {
        return cropConditionRepository.findSuitableCrops(temperature, humidity, ph, soilType, rainfall);
    }
    
    public List<CropCondition> getAllCrops() {
        return cropConditionRepository.findAll();
    }
    
    public CropCondition saveCropCondition(CropCondition cropCondition) {
        return cropConditionRepository.save(cropCondition);
    }
}