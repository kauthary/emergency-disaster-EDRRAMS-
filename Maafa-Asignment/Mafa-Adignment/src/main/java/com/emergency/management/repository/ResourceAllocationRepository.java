package com.emergency.management.repository;

import com.emergency.management.entity.ResourceAllocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceAllocationRepository extends JpaRepository<ResourceAllocation, Long> {
    List<ResourceAllocation> findByResourceResourceId(Long resourceId);
    List<ResourceAllocation> findByIncidentIncidentId(Long incidentId);
}
