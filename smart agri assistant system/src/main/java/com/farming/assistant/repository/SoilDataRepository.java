package com.farming.assistant.repository;

import com.farming.assistant.entity.SoilData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface SoilDataRepository extends JpaRepository<SoilData, Long> {
    
    @Query("SELECT s FROM SoilData s ORDER BY s.recordedAt DESC")
    List<SoilData> findLatestSoilData();
    
    Optional<SoilData> findTopByOrderByRecordedAtDesc();
    
    List<SoilData> findByRecordedAtBetween(LocalDateTime start, LocalDateTime end);
}