package com.farming.assistant.repository;

import com.farming.assistant.entity.CropCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CropConditionRepository extends JpaRepository<CropCondition, Long> {
    
    @Query("SELECT c FROM CropCondition c WHERE " +
           "(?1 BETWEEN c.minTemperature AND c.maxTemperature) AND " +
           "(?2 BETWEEN c.minHumidity AND c.maxHumidity) AND " +
           "(?3 BETWEEN c.minPh AND c.maxPh) AND " +
           "(c.soilType = ?4 OR c.soilType = 'Any') AND " +
           "(?5 BETWEEN c.minRainfall AND c.maxRainfall)")
    List<CropCondition> findSuitableCrops(Double temperature, Double humidity, 
                                         Double ph, String soilType, Double rainfall);
    
    List<CropCondition> findByCropNameContainingIgnoreCase(String cropName);
}