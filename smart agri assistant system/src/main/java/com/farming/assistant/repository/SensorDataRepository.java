package com.farming.assistant.repository;

import com.farming.assistant.entity.SensorData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SensorDataRepository extends JpaRepository<SensorData, Long> {
    List<SensorData> findByRecordedAtBetween(LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT s FROM SensorData s ORDER BY s.recordedAt DESC")
    List<SensorData> findLatestData();
}