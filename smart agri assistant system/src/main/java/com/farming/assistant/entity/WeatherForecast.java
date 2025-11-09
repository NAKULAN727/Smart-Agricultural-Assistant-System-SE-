package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "weather_forecast")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherForecast {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String location;
    
    @Column(name = "forecast_date")
    private LocalDate forecastDate;
    
    @Column(name = "max_temperature")
    private Double maxTemperature;
    
    @Column(name = "min_temperature")
    private Double minTemperature;
    
    private Double humidity;
    
    @Column(name = "rainfall_mm")
    private Double rainfallMm;
    
    @Column(name = "wind_speed")
    private Double windSpeed;
    
    private String condition;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}