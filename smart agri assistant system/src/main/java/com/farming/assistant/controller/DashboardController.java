package com.farming.assistant.controller;

import com.farming.assistant.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class DashboardController {
    
    private final SensorDataService sensorDataService;
    private final WeatherService weatherService;
    private final RecommendationService recommendationService;
    private final CropRecommendationService cropRecommendationService;
    private final IrrigationService irrigationService;
    private final FertilizerRecommendationService fertilizerRecommendationService;
    private final SoilDataService soilDataService;
    
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("sensorData", sensorDataService.getLatestData());
        model.addAttribute("weatherData", weatherService.getCurrentWeatherData());
        model.addAttribute("irrigationRecommendations", recommendationService.generateIrrigationRecommendations());
        model.addAttribute("fertilizerRecommendations", recommendationService.generateFertilizerRecommendations());
        model.addAttribute("cropPredictions", recommendationService.generateCropGrowthPredictions());
        
        // Add new dashboard data
        model.addAttribute("recommendedCrops", cropRecommendationService.getRecommendedCrops());
        model.addAttribute("latestIrrigation", irrigationService.getLatestSchedule().orElse(null));
        model.addAttribute("latestFertilizer", fertilizerRecommendationService.getLatestRecommendations().stream().findFirst().orElse(null));
        model.addAttribute("soilData", soilDataService.getLatestSoilReading().orElse(null));
        
        return "dashboard";
    }
    
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}