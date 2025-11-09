package com.farming.assistant.controller;

import com.farming.assistant.entity.SensorData;
import com.farming.assistant.service.SensorDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sensor")
@RequiredArgsConstructor
public class SensorDataController {
    
    private final SensorDataService sensorDataService;
    
    @GetMapping("/data")
    public String sensorDataPage(Model model) {
        model.addAttribute("sensorData", sensorDataService.getAllSensorData());
        model.addAttribute("newSensorData", new SensorData());
        return "sensor-data";
    }
    
    @PostMapping("/data")
    public String addSensorData(@ModelAttribute SensorData sensorData, Authentication auth) {
        sensorData.setRecordedBy(auth.getName());
        sensorDataService.saveSensorData(sensorData);
        return "redirect:/sensor/data";
    }
    
    @PostMapping("/data/delete/{id}")
    public String deleteSensorData(@PathVariable Long id) {
        sensorDataService.deleteSensorData(id);
        return "redirect:/sensor/data";
    }
}