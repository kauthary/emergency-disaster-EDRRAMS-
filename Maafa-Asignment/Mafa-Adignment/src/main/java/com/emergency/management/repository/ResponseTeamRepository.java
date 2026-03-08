package com.emergency.management.repository;

import com.emergency.management.entity.ResponseTeam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResponseTeamRepository extends JpaRepository<ResponseTeam, Long> {
    List<ResponseTeam> findByType(String type);
    ResponseTeam findByTeamName(String teamName);
}
