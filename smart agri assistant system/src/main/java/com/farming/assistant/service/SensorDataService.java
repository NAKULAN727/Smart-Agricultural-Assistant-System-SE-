package com.farming.assistant.service;

import com.farming.assistant.entity.SensorData;
import com.farming.assistant.repository.SensorDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SensorDataService {
    
    private final SensorDataRepository sensorDataRepository;
    
    public SensorData saveSensorData(SensorData sensorData) {
        sensorData.setRecordedAt(LocalDateTime.now());
        return sensorDataRepository.save(sensorData);
    }
    
    public List<SensorData> getAllSensorData() {
        return sensorDataRepository.findAll();
    }
    
    public List<SensorData> getDataBetweenDates(LocalDateTime start, LocalDateTime end) {
        return sensorDataRepository.findByRecordedAtBetween(start, end);
    }
    
    public void deleteSensorData(Long id) {
        sensorDataRepository.deleteById(id);
    }
    
    public List<SensorData> getLatestData() {
        return sensorDataRepository.findLatestData();
    }
}