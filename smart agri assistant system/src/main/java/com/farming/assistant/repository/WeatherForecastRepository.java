package com.farming.assistant.repository;

import com.farming.assistant.entity.WeatherForecast;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface WeatherForecastRepository extends JpaRepository<WeatherForecast, Long> {
    List<WeatherForecast> findByLocationAndForecastDateBetweenOrderByForecastDate(
        String location, LocalDate startDate, LocalDate endDate);
    
    @Query("SELECT w FROM WeatherForecast w WHERE w.location = ?1 AND w.forecastDate >= CURRENT_DATE ORDER BY w.forecastDate")
    List<WeatherForecast> findUpcomingForecastByLocation(String location);
    
    void deleteByLocationAndForecastDateBefore(String location, LocalDate date);
}