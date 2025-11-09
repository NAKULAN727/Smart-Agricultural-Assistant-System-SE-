package com.farming.assistant.controller;

import com.farming.assistant.entity.SensorData;
import com.farming.assistant.entity.WeatherData;
import com.farming.assistant.service.SensorDataService;
import com.farming.assistant.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ApiController {
    
    private final SensorDataService sensorDataService;
    private final WeatherService weatherService;
    
    @GetMapping("/sensor-data")
    public ResponseEntity<List<SensorData>> getAllSensorData() {
        return ResponseEntity.ok(sensorDataService.getAllSensorData());
    }
    
    @PostMapping("/sensor-data")
    public ResponseEntity<SensorData> addSensorData(@RequestBody SensorData sensorData) {
        return ResponseEntity.ok(sensorDataService.saveSensorData(sensorData));
    }
    
    @GetMapping("/weather-data")
    public ResponseEntity<List<WeatherData>> getCurrentWeatherData() {
        return ResponseEntity.ok(weatherService.getCurrentWeatherData());
    }
    
    @PostMapping("/weather/fetch/{city}")
    public ResponseEntity<WeatherData> fetchWeatherData(@PathVariable String city) {
        WeatherData data = weatherService.fetchAndSaveWeatherData(city);
        return data != null ? ResponseEntity.ok(data) : ResponseEntity.badRequest().build();
    }
}