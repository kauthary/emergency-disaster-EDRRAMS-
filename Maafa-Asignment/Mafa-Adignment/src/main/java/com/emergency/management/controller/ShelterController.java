package com.emergency.management.controller;

import com.emergency.management.entity.Shelter;
import com.emergency.management.repository.ShelterRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/shelters")
@CrossOrigin(origins = "*")
public class ShelterController {

    @Autowired
    private ShelterRepository shelterRepository;

    @GetMapping
    public List<Shelter> getAllShelters() {
        return shelterRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Shelter> getShelterById(@PathVariable Long id) {
        Optional<Shelter> shelter = shelterRepository.findById(id);
        return shelter.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Shelter> createShelter(@Valid @RequestBody Shelter shelter) {
        Shelter savedShelter = shelterRepository.save(shelter);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedShelter);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Shelter> updateShelter(@PathVariable Long id, @Valid @RequestBody Shelter shelterDetails) {
        return shelterRepository.findById(id)
                .map(shelter -> {
                    shelter.setName(shelterDetails.getName());
                    shelter.setLocation(shelterDetails.getLocation());
                    shelter.setCapacity(shelterDetails.getCapacity());
                    return ResponseEntity.ok(shelterRepository.save(shelter));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShelter(@PathVariable Long id) {
        return shelterRepository.findById(id)
                .map(shelter -> {
                    shelterRepository.delete(shelter);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/available")
    public List<Shelter> getAvailableShelters() {
        return shelterRepository.findAvailableShelters();
    }

    @GetMapping("/search")
    public List<Shelter> searchShelters(@RequestParam String name) {
        return shelterRepository.findByNameContaining(name);
    }
}
