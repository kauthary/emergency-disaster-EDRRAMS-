package com.emergency.management.repository;

import com.emergency.management.entity.Shelter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShelterRepository extends JpaRepository<Shelter, Long> {
    @Query("SELECT s FROM Shelter s WHERE s.capacity > (SELECT COUNT(v) FROM Victim v WHERE v.shelter.shelterId = s.shelterId)")
    List<Shelter> findAvailableShelters();
    
    List<Shelter> findByNameContaining(String name);
}
