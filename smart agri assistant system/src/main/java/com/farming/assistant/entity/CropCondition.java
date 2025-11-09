package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "crop_conditions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CropCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "crop_name", nullable = false)
    private String cropName;
    
    @Column(name = "min_temperature")
    private Double minTemperature;
    
    @Column(name = "max_temperature")
    private Double maxTemperature;
    
    @Column(name = "min_humidity")
    private Double minHumidity;
    
    @Column(name = "max_humidity")
    private Double maxHumidity;
    
    @Column(name = "soil_type")
    private String soilType;
    
    @Column(name = "min_ph")
    private Double minPh;
    
    @Column(name = "max_ph")
    private Double maxPh;
    
    @Column(name = "min_rainfall")
    private Double minRainfall;
    
    @Column(name = "max_rainfall")
    private Double maxRainfall;
    
    @Column(name = "growth_duration_days")
    private Integer growthDurationDays;
    
    @Column(name = "yield_potential")
    private String yieldPotential;
    
    private String description;
}