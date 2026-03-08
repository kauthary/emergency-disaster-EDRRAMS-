package com.emergency.management.controller;

import com.emergency.management.entity.Incident;
import com.emergency.management.entity.Shelter;
import com.emergency.management.entity.Victim;
import com.emergency.management.repository.IncidentRepository;
import com.emergency.management.repository.ShelterRepository;
import com.emergency.management.repository.VictimRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/victims")
@CrossOrigin(origins = "*")
public class VictimController {

    @Autowired
    private VictimRepository victimRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private ShelterRepository shelterRepository;

    @GetMapping
    public List<Victim> getAllVictims() {
        return victimRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Victim> getVictimById(@PathVariable Long id) {
        Optional<Victim> victim = victimRepository.findById(id);
        return victim.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Victim> createVictim(@Valid @RequestBody Victim victim) {
        if (victim.getIncident() != null && victim.getIncident().getIncidentId() != null) {
            Optional<Incident> incident = incidentRepository.findById(victim.getIncident().getIncidentId());
            incident.ifPresent(victim::setIncident);
        }
        if (victim.getShelter() != null && victim.getShelter().getShelterId() != null) {
            Optional<Shelter> shelter = shelterRepository.findById(victim.getShelter().getShelterId());
            shelter.ifPresent(victim::setShelter);
        }
        Victim savedVictim = victimRepository.save(victim);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedVictim);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Victim> updateVictim(@PathVariable Long id, @Valid @RequestBody Victim victimDetails) {
        return victimRepository.findById(id)
                .map(victim -> {
                    victim.setName(victimDetails.getName());
                    victim.setGender(victimDetails.getGender());
                    victim.setAge(victimDetails.getAge());
                    victim.setCondition(victimDetails.getCondition());
                    
                    if (victimDetails.getIncident() != null && victimDetails.getIncident().getIncidentId() != null) {
                        Optional<Incident> incident = incidentRepository.findById(victimDetails.getIncident().getIncidentId());
                        incident.ifPresent(victim::setIncident);
                    }
                    
                    if (victimDetails.getShelter() != null && victimDetails.getShelter().getShelterId() != null) {
                        Optional<Shelter> shelter = shelterRepository.findById(victimDetails.getShelter().getShelterId());
                        shelter.ifPresent(victim::setShelter);
                    }
                    
                    return ResponseEntity.ok(victimRepository.save(victim));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVictim(@PathVariable Long id) {
        return victimRepository.findById(id)
                .map(victim -> {
                    victimRepository.delete(victim);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/incident/{incidentId}")
    public List<Victim> getVictimsByIncident(@PathVariable Long incidentId) {
        return victimRepository.findByIncidentIncidentId(incidentId);
    }

    @GetMapping("/shelter/{shelterId}")
    public List<Victim> getVictimsByShelter(@PathVariable Long shelterId) {
        return victimRepository.findByShelterShelterId(shelterId);
    }

    @GetMapping("/gender/{gender}")
    public List<Victim> getVictimsByGender(@PathVariable String gender) {
        return victimRepository.findByGender(gender);
    }

    @GetMapping("/condition/{condition}")
    public List<Victim> getVictimsByCondition(@PathVariable String condition) {
        return victimRepository.findByCondition(condition);
    }

    @GetMapping("/age-range")
    public List<Victim> getVictimsByAgeRange(@RequestParam Integer minAge, @RequestParam Integer maxAge) {
        return victimRepository.findByAgeRange(minAge, maxAge);
    }
}
