package com.emergency.management.repository;

import com.emergency.management.entity.AidDistribution;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AidDistributionRepository extends JpaRepository<AidDistribution, Long> {
    List<AidDistribution> findByVictimVictimId(Long victimId);
    List<AidDistribution> findByResourceResourceId(Long resourceId);
    List<AidDistribution> findByShelterShelterId(Long shelterId);
    
    @Query("SELECT a FROM AidDistribution a WHERE a.dateGiven BETWEEN :startDate AND :endDate")
    List<AidDistribution> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
