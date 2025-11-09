package com.farming.assistant.controller;

import com.farming.assistant.entity.IrrigationSchedule;
import com.farming.assistant.service.IrrigationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/irrigation")
@RequiredArgsConstructor
public class IrrigationController {
    
    private final IrrigationService irrigationService;
    
    @GetMapping
    public String irrigationPage(Model model) {
        model.addAttribute("upcomingIrrigations", irrigationService.getUpcomingIrrigations());
        model.addAttribute("latestSchedule", irrigationService.getLatestSchedule().orElse(null));
        return "irrigation";
    }
    
    @PostMapping("/schedule")
    public String createSchedule(@RequestParam String cropName, 
                               @RequestParam Double fieldArea,
                               Authentication auth) {
        IrrigationSchedule schedule = irrigationService.calculateIrrigationSchedule(cropName, fieldArea);
        schedule.setCreatedBy(auth.getName());
        return "redirect:/irrigation";
    }
    
    @GetMapping("/api/irrigation-schedule")
    @ResponseBody
    public ResponseEntity<List<IrrigationSchedule>> getIrrigationSchedule() {
        return ResponseEntity.ok(irrigationService.getUpcomingIrrigations());
    }
}