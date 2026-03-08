package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;

@Entity
@Table(name = "resource_allocation")
@IdClass(ResourceAllocationId.class)
public class ResourceAllocation {
    
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_id", referencedColumnName = "resource_id")
    private Resource resource;
    
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "incident_id", referencedColumnName = "incident_id")
    private Incident incident;
    
    @Min(value = 1, message = "Quantity allocated must be positive")
    @Column(name = "quantity_allocated")
    private Integer quantityAllocated;
    
    // Constructors
    public ResourceAllocation() {}
    
    public ResourceAllocation(Resource resource, Incident incident, Integer quantityAllocated) {
        this.resource = resource;
        this.incident = incident;
        this.quantityAllocated = quantityAllocated;
    }
    
    // Getters and Setters
    public Resource getResource() {
        return resource;
    }
    
    public void setResource(Resource resource) {
        this.resource = resource;
    }
    
    public Incident getIncident() {
        return incident;
    }
    
    public void setIncident(Incident incident) {
        this.incident = incident;
    }
    
    public Integer getQuantityAllocated() {
        return quantityAllocated;
    }
    
    public void setQuantityAllocated(Integer quantityAllocated) {
        this.quantityAllocated = quantityAllocated;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        ResourceAllocation that = (ResourceAllocation) o;
        
        if (!resource.equals(that.resource)) return false;
        return incident.equals(that.incident);
    }
    
    @Override
    public int hashCode() {
        int result = resource.hashCode();
        result = 31 * result + incident.hashCode();
        return result;
    }
}
