package com.farming.assistant.service;

import com.farming.assistant.entity.SoilData;
import com.farming.assistant.repository.SoilDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SoilDataService {
    
    private final SoilDataRepository soilDataRepository;
    
    public SoilData saveSoilData(SoilData soilData) {
        soilData.setRecordedAt(LocalDateTime.now());
        return soilDataRepository.save(soilData);
    }
    
    public List<SoilData> getAllSoilData() {
        return soilDataRepository.findAll();
    }
    
    public List<SoilData> getLatestSoilData() {
        return soilDataRepository.findLatestSoilData();
    }
    
    public Optional<SoilData> getLatestSoilReading() {
        return soilDataRepository.findTopByOrderByRecordedAtDesc();
    }
    
    public List<SoilData> getDataBetweenDates(LocalDateTime start, LocalDateTime end) {
        return soilDataRepository.findByRecordedAtBetween(start, end);
    }
    
    public void deleteSoilData(Long id) {
        soilDataRepository.deleteById(id);
    }
}