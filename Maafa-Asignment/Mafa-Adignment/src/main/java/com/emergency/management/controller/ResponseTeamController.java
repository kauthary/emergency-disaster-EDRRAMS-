package com.emergency.management.controller;

import com.emergency.management.entity.ResponseTeam;
import com.emergency.management.repository.ResponseTeamRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/teams")
@CrossOrigin(origins = "*")
public class ResponseTeamController {

    @Autowired
    private ResponseTeamRepository responseTeamRepository;

    @GetMapping
    public List<ResponseTeam> getAllTeams() {
        return responseTeamRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseTeam> getTeamById(@PathVariable Long id) {
        Optional<ResponseTeam> team = responseTeamRepository.findById(id);
        return team.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ResponseTeam> createTeam(@Valid @RequestBody ResponseTeam team) {
        ResponseTeam savedTeam = responseTeamRepository.save(team);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTeam);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseTeam> updateTeam(@PathVariable Long id, @Valid @RequestBody ResponseTeam teamDetails) {
        return responseTeamRepository.findById(id)
                .map(team -> {
                    team.setTeamName(teamDetails.getTeamName());
                    team.setContact(teamDetails.getContact());
                    team.setType(teamDetails.getType());
                    return ResponseEntity.ok(responseTeamRepository.save(team));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeam(@PathVariable Long id) {
        return responseTeamRepository.findById(id)
                .map(team -> {
                    responseTeamRepository.delete(team);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/type/{type}")
    public List<ResponseTeam> getTeamsByType(@PathVariable String type) {
        return responseTeamRepository.findByType(type);
    }

    @GetMapping("/name/{teamName}")
    public ResponseEntity<ResponseTeam> getTeamByName(@PathVariable String teamName) {
        ResponseTeam team = responseTeamRepository.findByTeamName(teamName);
        if (team != null) {
            return ResponseEntity.ok(team);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
