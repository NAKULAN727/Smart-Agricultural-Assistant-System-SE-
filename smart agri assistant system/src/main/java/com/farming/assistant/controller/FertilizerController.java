package com.farming.assistant.controller;

import com.farming.assistant.entity.FertilizerRecommendation;
import com.farming.assistant.service.FertilizerRecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/fertilizer")
@RequiredArgsConstructor
public class FertilizerController {
    
    private final FertilizerRecommendationService fertilizerRecommendationService;
    
    @GetMapping
    public String fertilizerPage(Model model) {
        model.addAttribute("recommendations", fertilizerRecommendationService.getLatestRecommendations());
        model.addAttribute("guidelines", fertilizerRecommendationService.getAllGuidelines());
        return "fertilizer";
    }
    
    @PostMapping("/recommend")
    public String generateRecommendation(@RequestParam String cropName,
                                       @RequestParam Double fieldArea,
                                       @RequestParam(defaultValue = "vegetative") String growthStage,
                                       Authentication auth) {
        fertilizerRecommendationService.generateRecommendation(cropName, fieldArea, growthStage, auth.getName());
        return "redirect:/fertilizer";
    }
}