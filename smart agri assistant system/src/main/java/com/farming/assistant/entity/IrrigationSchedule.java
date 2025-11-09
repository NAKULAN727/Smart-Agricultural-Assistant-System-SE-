package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "irrigation_schedule")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class IrrigationSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "crop_name")
    private String cropName;
    
    @Column(name = "next_irrigation_date")
    private LocalDate nextIrrigationDate;
    
    @Column(name = "water_required_liters")
    private Double waterRequiredLiters;
    
    @Column(name = "irrigation_frequency_days")
    private Integer irrigationFrequencyDays;
    
    @Column(name = "soil_moisture_threshold")
    private Double soilMoistureThreshold;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "created_by")
    private String createdBy;
    
    private String notes;
}