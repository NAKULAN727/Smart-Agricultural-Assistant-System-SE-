package com.farming.assistant.repository;

import com.farming.assistant.entity.FertilizerRecommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface FertilizerRecommendationRepository extends JpaRepository<FertilizerRecommendation, Long> {
    
    List<FertilizerRecommendation> findByCropNameIgnoreCase(String cropName);
    
    @Query("SELECT f FROM FertilizerRecommendation f ORDER BY f.createdAt DESC")
    List<FertilizerRecommendation> findLatestRecommendations();
    
    Optional<FertilizerRecommendation> findTopByOrderByCreatedAtDesc();
    
    List<FertilizerRecommendation> findByCreatedAtBetween(LocalDateTime start, LocalDateTime end);
}