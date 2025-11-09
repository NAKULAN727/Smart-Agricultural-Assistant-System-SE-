package com.farming.assistant.service;

import com.farming.assistant.entity.FertilizerGuideline;
import com.farming.assistant.entity.FertilizerRecommendation;
import com.farming.assistant.entity.SoilData;
import com.farming.assistant.repository.FertilizerGuidelineRepository;
import com.farming.assistant.repository.FertilizerRecommendationRepository;
import com.farming.assistant.repository.SoilDataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class FertilizerRecommendationService {
    
    private final FertilizerGuidelineRepository fertilizerGuidelineRepository;
    private final FertilizerRecommendationRepository fertilizerRecommendationRepository;
    private final SoilDataRepository soilDataRepository;
    
    public FertilizerRecommendation generateRecommendation(String cropName, Double fieldAreaHectares, 
                                                         String growthStage, String username) {
        List<FertilizerGuideline> guidelines = fertilizerGuidelineRepository
            .findByCropNameIgnoreCaseAndGrowthStageIgnoreCase(cropName, growthStage);
        
        if (guidelines.isEmpty()) {
            guidelines = fertilizerGuidelineRepository.findByCropNameIgnoreCase(cropName);
        }
        
        if (guidelines.isEmpty()) {
            return createDefaultRecommendation(cropName, fieldAreaHectares, username);
        }
        
        FertilizerGuideline guideline = guidelines.get(0);
        Optional<SoilData> latestSoil = soilDataRepository.findTopByOrderByRecordedAtDesc();
        
        FertilizerRecommendation recommendation = new FertilizerRecommendation();
        recommendation.setCropName(cropName);
        recommendation.setFieldAreaHectares(fieldAreaHectares);
        recommendation.setCreatedBy(username);
        
        Double nitrogenDosage = guideline.getNitrogenRequirement() * fieldAreaHectares;
        Double phosphorusDosage = guideline.getPhosphorusRequirement() * fieldAreaHectares;
        Double potassiumDosage = guideline.getPotassiumRequirement() * fieldAreaHectares;
        
        if (latestSoil.isPresent()) {
            SoilData soil = latestSoil.get();
            nitrogenDosage = adjustNitrogenDosage(nitrogenDosage, soil.getNitrogenLevel());
            phosphorusDosage = adjustPhosphorusDosage(phosphorusDosage, soil.getPhosphorusLevel());
            potassiumDosage = adjustPotassiumDosage(potassiumDosage, soil.getPotassiumLevel());
        }
        
        recommendation.setNitrogenDosage(nitrogenDosage);
        recommendation.setPhosphorusDosage(phosphorusDosage);
        recommendation.setPotassiumDosage(potassiumDosage);
        
        String fertilizerType = determineFertilizerType(nitrogenDosage, phosphorusDosage, potassiumDosage);
        recommendation.setRecommendedFertilizer(fertilizerType);
        
        Double totalFertilizer = calculateTotalFertilizer(nitrogenDosage, phosphorusDosage, potassiumDosage, fertilizerType);
        recommendation.setTotalFertilizerKg(totalFertilizer);
        
        recommendation.setApplicationDate(LocalDateTime.now().plusDays(
            guideline.getTimingDaysAfterPlanting() != null ? guideline.getTimingDaysAfterPlanting() : 7));
        
        recommendation.setRecommendations(generateRecommendationText(guideline, recommendation, latestSoil.orElse(null)));
        
        return fertilizerRecommendationRepository.save(recommendation);
    }
    
    private FertilizerRecommendation createDefaultRecommendation(String cropName, Double fieldAreaHectares, String username) {
        FertilizerRecommendation recommendation = new FertilizerRecommendation();
        recommendation.setCropName(cropName);
        recommendation.setFieldAreaHectares(fieldAreaHectares);
        recommendation.setCreatedBy(username);
        recommendation.setNitrogenDosage(50.0 * fieldAreaHectares);
        recommendation.setPhosphorusDosage(30.0 * fieldAreaHectares);
        recommendation.setPotassiumDosage(40.0 * fieldAreaHectares);
        recommendation.setRecommendedFertilizer("NPK 10-10-10");
        recommendation.setTotalFertilizerKg(120.0 * fieldAreaHectares);
        recommendation.setApplicationDate(LocalDateTime.now().plusDays(7));
        recommendation.setRecommendations("Default recommendation - no specific guidelines available for " + cropName);
        
        return fertilizerRecommendationRepository.save(recommendation);
    }
    
    private Double adjustNitrogenDosage(Double baseDosage, Double soilNitrogen) {
        if (soilNitrogen == null) return baseDosage;
        
        if (soilNitrogen < 20) return baseDosage * 1.2;
        else if (soilNitrogen > 50) return baseDosage * 0.8;
        return baseDosage;
    }
    
    private Double adjustPhosphorusDosage(Double baseDosage, Double soilPhosphorus) {
        if (soilPhosphorus == null) return baseDosage;
        
        if (soilPhosphorus < 15) return baseDosage * 1.3;
        else if (soilPhosphorus > 40) return baseDosage * 0.7;
        return baseDosage;
    }
    
    private Double adjustPotassiumDosage(Double baseDosage, Double soilPotassium) {
        if (soilPotassium == null) return baseDosage;
        
        if (soilPotassium < 100) return baseDosage * 1.2;
        else if (soilPotassium > 200) return baseDosage * 0.8;
        return baseDosage;
    }
    
    private String determineFertilizerType(Double nitrogen, Double phosphorus, Double potassium) {
        Double total = nitrogen + phosphorus + potassium;
        Double nRatio = nitrogen / total;
        Double pRatio = phosphorus / total;
        Double kRatio = potassium / total;
        
        if (nRatio > 0.4) return "Urea (46-0-0)";
        else if (pRatio > 0.4) return "DAP (18-46-0)";
        else if (kRatio > 0.4) return "MOP (0-0-60)";
        else return "NPK 10-10-10";
    }
    
    private Double calculateTotalFertilizer(Double nitrogen, Double phosphorus, Double potassium, String fertilizerType) {
        return switch (fertilizerType) {
            case "Urea (46-0-0)" -> nitrogen / 0.46;
            case "DAP (18-46-0)" -> Math.max(nitrogen / 0.18, phosphorus / 0.46);
            case "MOP (0-0-60)" -> potassium / 0.60;
            default -> (nitrogen + phosphorus + potassium) / 0.30;
        };
    }
    
    private String generateRecommendationText(FertilizerGuideline guideline, 
                                            FertilizerRecommendation recommendation, 
                                            SoilData soilData) {
        StringBuilder text = new StringBuilder();
        
        text.append(String.format("Recommended fertilizer for %s: %s\n", 
            recommendation.getCropName(), recommendation.getRecommendedFertilizer()));
        
        text.append(String.format("Total amount needed: %.1f kg for %.1f hectares\n", 
            recommendation.getTotalFertilizerKg(), recommendation.getFieldAreaHectares()));
        
        text.append(String.format("NPK breakdown: N=%.1f kg, P=%.1f kg, K=%.1f kg\n", 
            recommendation.getNitrogenDosage(), 
            recommendation.getPhosphorusDosage(), 
            recommendation.getPotassiumDosage()));
        
        if (guideline.getApplicationMethod() != null) {
            text.append(String.format("Application method: %s\n", guideline.getApplicationMethod()));
        }
        
        if (soilData != null) {
            text.append("Soil analysis considered in calculations.\n");
        }
        
        text.append("Apply during cool hours and water immediately after application.");
        
        return text.toString();
    }
    
    public List<FertilizerRecommendation> getLatestRecommendations() {
        return fertilizerRecommendationRepository.findLatestRecommendations();
    }
    
    public List<FertilizerGuideline> getAllGuidelines() {
        return fertilizerGuidelineRepository.findAll();
    }
    
    public FertilizerGuideline saveGuideline(FertilizerGuideline guideline) {
        return fertilizerGuidelineRepository.save(guideline);
    }
}