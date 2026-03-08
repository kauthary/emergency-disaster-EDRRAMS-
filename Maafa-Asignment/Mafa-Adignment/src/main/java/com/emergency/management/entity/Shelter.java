package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "shelter")
public class Shelter {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "shelter_id")
    private Long shelterId;
    
    @Size(max = 120, message = "Name must not exceed 120 characters")
    @Column(name = "name")
    private String name;
    
    @Column(name = "location", columnDefinition = "TEXT")
    private String location;
    
    @Min(value = 0, message = "Capacity must be non-negative")
    @Column(name = "capacity")
    private Integer capacity;
    
    // Constructors
    public Shelter() {}
    
    public Shelter(String name, String location, Integer capacity) {
        this.name = name;
        this.location = location;
        this.capacity = capacity;
    }
    
    // Getters and Setters
    public Long getShelterId() {
        return shelterId;
    }
    
    public void setShelterId(Long shelterId) {
        this.shelterId = shelterId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public Integer getCapacity() {
        return capacity;
    }
    
    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }
}
