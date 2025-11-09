package com.farming.assistant.repository;

import com.farming.assistant.entity.FertilizerGuideline;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FertilizerGuidelineRepository extends JpaRepository<FertilizerGuideline, Long> {
    
    List<FertilizerGuideline> findByCropNameIgnoreCase(String cropName);
    
    List<FertilizerGuideline> findByCropNameIgnoreCaseAndGrowthStageIgnoreCase(String cropName, String growthStage);
    
    List<FertilizerGuideline> findByGrowthStageIgnoreCase(String growthStage);
}