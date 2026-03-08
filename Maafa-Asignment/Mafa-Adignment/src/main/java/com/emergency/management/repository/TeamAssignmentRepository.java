package com.emergency.management.repository;

import com.emergency.management.entity.TeamAssignment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamAssignmentRepository extends JpaRepository<TeamAssignment, Long> {
    List<TeamAssignment> findByIncidentIncidentId(Long incidentId);
    List<TeamAssignment> findByTeamTeamId(Long teamId);
}
