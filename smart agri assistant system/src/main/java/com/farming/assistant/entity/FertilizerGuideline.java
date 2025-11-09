package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "fertilizer_guidelines")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FertilizerGuideline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "crop_name", nullable = false)
    private String cropName;
    
    @Column(name = "growth_stage")
    private String growthStage;
    
    @Column(name = "nitrogen_requirement_kg_per_hectare")
    private Double nitrogenRequirement;
    
    @Column(name = "phosphorus_requirement_kg_per_hectare")
    private Double phosphorusRequirement;
    
    @Column(name = "potassium_requirement_kg_per_hectare")
    private Double potassiumRequirement;
    
    @Column(name = "fertilizer_type")
    private String fertilizerType;
    
    @Column(name = "application_method")
    private String applicationMethod;
    
    @Column(name = "timing_days_after_planting")
    private Integer timingDaysAfterPlanting;
    
    private String notes;
}