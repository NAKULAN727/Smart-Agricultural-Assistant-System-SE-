package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "soil_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SoilData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "soil_type")
    private String soilType;
    
    @Column(name = "ph_level")
    private Double phLevel;
    
    @Column(name = "moisture_percentage")
    private Double moisturePercentage;
    
    @Column(name = "nitrogen_level")
    private Double nitrogenLevel;
    
    @Column(name = "phosphorus_level")
    private Double phosphorusLevel;
    
    @Column(name = "potassium_level")
    private Double potassiumLevel;
    
    @Column(name = "recorded_at")
    private LocalDateTime recordedAt = LocalDateTime.now();
    
    @Column(name = "recorded_by")
    private String recordedBy;
}