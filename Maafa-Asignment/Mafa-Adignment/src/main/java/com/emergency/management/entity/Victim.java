package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "victim")
public class Victim {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "victim_id")
    private Long victimId;
    
    @Size(max = 120, message = "Name must not exceed 120 characters")
    @Column(name = "name")
    private String name;
    
    @Size(max = 10, message = "Gender must not exceed 10 characters")
    @Column(name = "gender")
    private String gender;
    
    @Min(value = 0, message = "Age must be non-negative")
    @Column(name = "age")
    private Integer age;
    
    @Column(name = "condition", columnDefinition = "TEXT")
    private String condition;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "incident_id", referencedColumnName = "incident_id")
    private Incident incident;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shelter_id", referencedColumnName = "shelter_id")
    private Shelter shelter;
    
    // Constructors
    public Victim() {}
    
    public Victim(String name, String gender, Integer age, String condition, Incident incident, Shelter shelter) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.condition = condition;
        this.incident = incident;
        this.shelter = shelter;
    }
    
    // Getters and Setters
    public Long getVictimId() {
        return victimId;
    }
    
    public void setVictimId(Long victimId) {
        this.victimId = victimId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }
    
    public Integer getAge() {
        return age;
    }
    
    public void setAge(Integer age) {
        this.age = age;
    }
    
    public String getCondition() {
        return condition;
    }
    
    public void setCondition(String condition) {
        this.condition = condition;
    }
    
    public Incident getIncident() {
        return incident;
    }
    
    public void setIncident(Incident incident) {
        this.incident = incident;
    }
    
    public Shelter getShelter() {
        return shelter;
    }
    
    public void setShelter(Shelter shelter) {
        this.shelter = shelter;
    }
}
