package com.farming.assistant.repository;

import com.farming.assistant.entity.IrrigationSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface IrrigationScheduleRepository extends JpaRepository<IrrigationSchedule, Long> {
    
    @Query("SELECT i FROM IrrigationSchedule i WHERE i.nextIrrigationDate >= CURRENT_DATE ORDER BY i.nextIrrigationDate")
    List<IrrigationSchedule> findUpcomingIrrigations();
    
    Optional<IrrigationSchedule> findTopByOrderByCreatedAtDesc();
    
    List<IrrigationSchedule> findByCropNameIgnoreCase(String cropName);
    
    @Query("SELECT i FROM IrrigationSchedule i WHERE i.nextIrrigationDate BETWEEN ?1 AND ?2")
    List<IrrigationSchedule> findByDateRange(LocalDate startDate, LocalDate endDate);
}