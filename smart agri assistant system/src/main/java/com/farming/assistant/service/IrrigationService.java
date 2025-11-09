package com.farming.assistant.service;

import com.farming.assistant.entity.IrrigationSchedule;
import com.farming.assistant.entity.SensorData;
import com.farming.assistant.repository.IrrigationScheduleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IrrigationService {
    
    private final IrrigationScheduleRepository irrigationScheduleRepository;
    private final SensorDataService sensorDataService;
    
    public IrrigationSchedule calculateIrrigationSchedule(String cropName, Double fieldAreaHectares) {
        List<SensorData> latestSensorData = sensorDataService.getLatestData();
        
        if (latestSensorData.isEmpty()) {
            return createDefaultSchedule(cropName, fieldAreaHectares);
        }
        
        SensorData sensorData = latestSensorData.get(0);
        Double currentMoisture = sensorData.getSoilMoisture();
        Double temperature = sensorData.getSoilTemperature();
        
        IrrigationSchedule schedule = new IrrigationSchedule();
        schedule.setCropName(cropName);
        
        int frequency = calculateFrequency(cropName, currentMoisture, temperature);
        schedule.setIrrigationFrequencyDays(frequency);
        
        LocalDate nextDate = LocalDate.now().plusDays(frequency);
        schedule.setNextIrrigationDate(nextDate);
        
        Double waterRequired = calculateWaterRequirement(cropName, fieldAreaHectares, currentMoisture, temperature);
        schedule.setWaterRequiredLiters(waterRequired);
        
        schedule.setSoilMoistureThreshold(getMoistureThreshold(cropName));
        schedule.setNotes(generateRecommendationNotes(cropName, currentMoisture, temperature));
        
        return irrigationScheduleRepository.save(schedule);
    }
    
    private IrrigationSchedule createDefaultSchedule(String cropName, Double fieldAreaHectares) {
        IrrigationSchedule schedule = new IrrigationSchedule();
        schedule.setCropName(cropName);
        schedule.setIrrigationFrequencyDays(3);
        schedule.setNextIrrigationDate(LocalDate.now().plusDays(3));
        schedule.setWaterRequiredLiters(fieldAreaHectares * 1000);
        schedule.setSoilMoistureThreshold(30.0);
        schedule.setNotes("Default schedule - no sensor data available");
        
        return irrigationScheduleRepository.save(schedule);
    }
    
    private int calculateFrequency(String cropName, Double moisture, Double temperature) {
        int baseFrequency = switch (cropName.toLowerCase()) {
            case "rice", "wheat" -> 2;
            case "corn", "maize" -> 3;
            case "tomato", "potato" -> 2;
            case "cotton" -> 4;
            default -> 3;
        };
        
        if (moisture < 20) baseFrequency = Math.max(1, baseFrequency - 1);
        else if (moisture > 60) baseFrequency += 2;
        
        if (temperature > 30) baseFrequency = Math.max(1, baseFrequency - 1);
        else if (temperature < 15) baseFrequency += 1;
        
        return Math.min(7, baseFrequency);
    }
    
    private Double calculateWaterRequirement(String cropName, Double hectares, Double moisture, Double temperature) {
        Double baseRequirement = switch (cropName.toLowerCase()) {
            case "rice" -> 2000.0;
            case "wheat" -> 800.0;
            case "corn", "maize" -> 1200.0;
            case "tomato" -> 1500.0;
            case "potato" -> 1000.0;
            case "cotton" -> 900.0;
            default -> 1000.0;
        };
        
        Double moistureAdjustment = Math.max(0.5, (60 - moisture) / 60);
        Double temperatureAdjustment = temperature > 25 ? 1.2 : 1.0;
        
        return baseRequirement * hectares * moistureAdjustment * temperatureAdjustment;
    }
    
    private Double getMoistureThreshold(String cropName) {
        return switch (cropName.toLowerCase()) {
            case "rice" -> 50.0;
            case "wheat" -> 25.0;
            case "corn", "maize" -> 30.0;
            case "tomato" -> 35.0;
            case "potato" -> 30.0;
            case "cotton" -> 25.0;
            default -> 30.0;
        };
    }
    
    private String generateRecommendationNotes(String cropName, Double moisture, Double temperature) {
        StringBuilder notes = new StringBuilder();
        
        if (moisture < 20) {
            notes.append("Urgent irrigation needed - soil moisture critically low. ");
        } else if (moisture < 30) {
            notes.append("Irrigation recommended soon - soil moisture below optimal. ");
        }
        
        if (temperature > 35) {
            notes.append("High temperature detected - consider early morning irrigation. ");
        }
        
        if (notes.length() == 0) {
            notes.append("Soil conditions are optimal. Follow regular irrigation schedule.");
        }
        
        return notes.toString();
    }
    
    public List<IrrigationSchedule> getUpcomingIrrigations() {
        return irrigationScheduleRepository.findUpcomingIrrigations();
    }
    
    public Optional<IrrigationSchedule> getLatestSchedule() {
        return irrigationScheduleRepository.findTopByOrderByCreatedAtDesc();
    }
}