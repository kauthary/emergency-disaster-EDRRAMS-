package com.emergency.management.repository;

import com.emergency.management.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByType(String type);
    List<Resource> findByStatus(String status);
    
    @Query("SELECT r FROM Resource r WHERE r.quantity > 0 AND r.status = 'Available'")
    List<Resource> findAvailableResources();
    
    @Query("SELECT r FROM Resource r WHERE r.quantity < 10")
    List<Resource> findLowStockResources();
}
