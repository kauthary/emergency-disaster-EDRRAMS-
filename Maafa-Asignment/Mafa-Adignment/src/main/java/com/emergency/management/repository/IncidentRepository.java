package com.emergency.management.repository;

import com.emergency.management.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
    List<Incident> findByStatus(String status);
    List<Incident> findByType(String type);
    List<Incident> findByUserUserId(Long userId);
    
    @Query("SELECT i FROM Incident i WHERE i.datetime BETWEEN :startDate AND :endDate")
    List<Incident> findByDateRange(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT i FROM Incident i WHERE i.location LIKE %:location%")
    List<Incident> findByLocationContaining(@Param("location") String location);
}
