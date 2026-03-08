package com.emergency.management.repository;

import com.emergency.management.entity.Victim;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VictimRepository extends JpaRepository<Victim, Long> {
    List<Victim> findByIncidentIncidentId(Long incidentId);
    List<Victim> findByShelterShelterId(Long shelterId);
    List<Victim> findByGender(String gender);
    List<Victim> findByCondition(String condition);
    
    @Query("SELECT v FROM Victim v WHERE v.age BETWEEN :minAge AND :maxAge")
    List<Victim> findByAgeRange(@Param("minAge") Integer minAge, @Param("maxAge") Integer maxAge);
    
    @Query("SELECT COUNT(v) FROM Victim v WHERE v.shelter.shelterId = :shelterId")
    Long countByShelterId(@Param("shelterId") Long shelterId);
}
