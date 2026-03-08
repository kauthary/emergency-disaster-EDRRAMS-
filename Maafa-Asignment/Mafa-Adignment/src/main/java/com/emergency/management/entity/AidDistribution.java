package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import java.time.LocalDateTime;

@Entity
@Table(name = "aid_distribution")
public class AidDistribution {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "aid_id")
    private Long aidId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "victim_id", referencedColumnName = "victim_id")
    private Victim victim;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_id", referencedColumnName = "resource_id")
    private Resource resource;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shelter_id", referencedColumnName = "shelter_id")
    private Shelter shelter;
    
    @Min(value = 1, message = "Quantity must be positive")
    @Column(name = "quantity")
    private Integer quantity;
    
    @Column(name = "date_given")
    private LocalDateTime dateGiven;
    
    // Constructors
    public AidDistribution() {}
    
    public AidDistribution(Victim victim, Resource resource, Shelter shelter, Integer quantity, LocalDateTime dateGiven) {
        this.victim = victim;
        this.resource = resource;
        this.shelter = shelter;
        this.quantity = quantity;
        this.dateGiven = dateGiven;
    }
    
    // Getters and Setters
    public Long getAidId() {
        return aidId;
    }
    
    public void setAidId(Long aidId) {
        this.aidId = aidId;
    }
    
    public Victim getVictim() {
        return victim;
    }
    
    public void setVictim(Victim victim) {
        this.victim = victim;
    }
    
    public Resource getResource() {
        return resource;
    }
    
    public void setResource(Resource resource) {
        this.resource = resource;
    }
    
    public Shelter getShelter() {
        return shelter;
    }
    
    public void setShelter(Shelter shelter) {
        this.shelter = shelter;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public LocalDateTime getDateGiven() {
        return dateGiven;
    }
    
    public void setDateGiven(LocalDateTime dateGiven) {
        this.dateGiven = dateGiven;
    }
}
