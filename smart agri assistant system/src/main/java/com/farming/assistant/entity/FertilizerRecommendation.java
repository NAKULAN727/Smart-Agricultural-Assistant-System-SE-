package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "fertilizer_recommendations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FertilizerRecommendation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "crop_name")
    private String cropName;
    
    @Column(name = "field_area_hectares")
    private Double fieldAreaHectares;
    
    @Column(name = "recommended_fertilizer")
    private String recommendedFertilizer;
    
    @Column(name = "nitrogen_dosage_kg")
    private Double nitrogenDosage;
    
    @Column(name = "phosphorus_dosage_kg")
    private Double phosphorusDosage;
    
    @Column(name = "potassium_dosage_kg")
    private Double potassiumDosage;
    
    @Column(name = "total_fertilizer_kg")
    private Double totalFertilizerKg;
    
    @Column(name = "application_date")
    private LocalDateTime applicationDate;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(name = "created_by")
    private String createdBy;
    
    private String recommendations;
}