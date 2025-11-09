package com.farming.assistant.controller;

import com.farming.assistant.entity.CropCondition;
import com.farming.assistant.entity.SoilData;
import com.farming.assistant.service.CropRecommendationService;
import com.farming.assistant.service.SoilDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/crops")
@RequiredArgsConstructor
public class CropRecommendationController {
    
    private final CropRecommendationService cropRecommendationService;
    private final SoilDataService soilDataService;
    
    @GetMapping("/recommendations")
    public String cropRecommendationsPage(Model model) {
        model.addAttribute("recommendedCrops", cropRecommendationService.getRecommendedCrops());
        model.addAttribute("allCrops", cropRecommendationService.getAllCrops());
        model.addAttribute("newSoilData", new SoilData());
        model.addAttribute("soilData", soilDataService.getLatestSoilData());
        return "crop-recommendations";
    }
    
    @PostMapping("/soil-data")
    public String addSoilData(@ModelAttribute SoilData soilData, Authentication auth) {
        soilData.setRecordedBy(auth.getName());
        soilDataService.saveSoilData(soilData);
        return "redirect:/crops/recommendations";
    }
    
    @PostMapping("/soil-data/delete/{id}")
    public String deleteSoilData(@PathVariable Long id) {
        soilDataService.deleteSoilData(id);
        return "redirect:/crops/recommendations";
    }
    
    @GetMapping("/api/recommend-crops")
    @ResponseBody
    public ResponseEntity<List<CropCondition>> getRecommendedCrops(
            @RequestParam(required = false) Double temperature,
            @RequestParam(required = false) Double humidity,
            @RequestParam(required = false) Double ph,
            @RequestParam(required = false) String soilType,
            @RequestParam(required = false) Double rainfall) {
        
        if (temperature != null && humidity != null && ph != null && soilType != null && rainfall != null) {
            return ResponseEntity.ok(cropRecommendationService.getRecommendedCrops(
                temperature, humidity, ph, soilType, rainfall));
        } else {
            return ResponseEntity.ok(cropRecommendationService.getRecommendedCrops());
        }
    }
}