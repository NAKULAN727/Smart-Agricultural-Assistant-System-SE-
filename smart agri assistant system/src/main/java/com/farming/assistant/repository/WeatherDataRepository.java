package com.farming.assistant.repository;

import com.farming.assistant.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WeatherDataRepository extends JpaRepository<WeatherData, Long> {
    List<WeatherData> findByLocationAndFetchedAtBetween(String location, LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT w FROM WeatherData w WHERE w.forecastDate IS NULL ORDER BY w.fetchedAt DESC")
    List<WeatherData> findCurrentWeatherData();
    
    @Query("SELECT w FROM WeatherData w WHERE w.forecastDate IS NOT NULL ORDER BY w.forecastDate ASC")
    List<WeatherData> findForecastData();
}