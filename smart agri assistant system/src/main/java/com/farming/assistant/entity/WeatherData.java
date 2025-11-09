package com.farming.assistant.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "weather_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Double temperature;
    private Double humidity;
    private Double pressure;
    
    @Column(name = "wind_speed")
    private Double windSpeed;
    
    private String description;
    private String location;
    
    @Column(name = "fetched_at")
    private LocalDateTime fetchedAt = LocalDateTime.now();
    
    @Column(name = "forecast_date")
    private LocalDateTime forecastDate;
}