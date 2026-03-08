package com.emergency.management.controller;

import com.emergency.management.entity.Incident;
import com.emergency.management.entity.User;
import com.emergency.management.repository.IncidentRepository;
import com.emergency.management.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(origins = "*")
public class IncidentController {

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getIncidentById(@PathVariable Long id) {
        Optional<Incident> incident = incidentRepository.findById(id);
        return incident.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Incident> createIncident(@Valid @RequestBody Incident incident) {
        if (incident.getUser() != null && incident.getUser().getUserId() != null) {
            Optional<User> user = userRepository.findById(incident.getUser().getUserId());
            user.ifPresent(incident::setUser);
        }
        if (incident.getDatetime() == null) {
            incident.setDatetime(LocalDateTime.now());
        }
        Incident savedIncident = incidentRepository.save(incident);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedIncident);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Incident> updateIncident(@PathVariable Long id, @Valid @RequestBody Incident incidentDetails) {
        return incidentRepository.findById(id)
                .map(incident -> {
                    incident.setTitle(incidentDetails.getTitle());
                    incident.setType(incidentDetails.getType());
                    incident.setLocation(incidentDetails.getLocation());
                    incident.setDatetime(incidentDetails.getDatetime());
                    incident.setStatus(incidentDetails.getStatus());
                    if (incidentDetails.getUser() != null && incidentDetails.getUser().getUserId() != null) {
                        Optional<User> user = userRepository.findById(incidentDetails.getUser().getUserId());
                        user.ifPresent(incident::setUser);
                    }
                    return ResponseEntity.ok(incidentRepository.save(incident));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteIncident(@PathVariable Long id) {
        return incidentRepository.findById(id)
                .map(incident -> {
                    incidentRepository.delete(incident);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/status/{status}")
    public List<Incident> getIncidentsByStatus(@PathVariable String status) {
        return incidentRepository.findByStatus(status);
    }

    @GetMapping("/type/{type}")
    public List<Incident> getIncidentsByType(@PathVariable String type) {
        return incidentRepository.findByType(type);
    }

    @GetMapping("/user/{userId}")
    public List<Incident> getIncidentsByUser(@PathVariable Long userId) {
        return incidentRepository.findByUserUserId(userId);
    }

    @GetMapping("/search")
    public List<Incident> searchIncidents(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        if (startDate != null && endDate != null) {
            return incidentRepository.findByDateRange(startDate, endDate);
        } else if (location != null) {
            return incidentRepository.findByLocationContaining(location);
        }
        return incidentRepository.findAll();
    }
}
