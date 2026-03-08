package com.emergency.management.entity;

import java.io.Serializable;
import java.util.Objects;

public class ResourceAllocationId implements Serializable {
    
    private Long resource;
    private Long incident;
    
    public ResourceAllocationId() {}
    
    public ResourceAllocationId(Long resource, Long incident) {
        this.resource = resource;
        this.incident = incident;
    }
    
    public Long getResource() {
        return resource;
    }
    
    public void setResource(Long resource) {
        this.resource = resource;
    }
    
    public Long getIncident() {
        return incident;
    }
    
    public void setIncident(Long incident) {
        this.incident = incident;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        ResourceAllocationId that = (ResourceAllocationId) o;
        
        if (!Objects.equals(resource, that.resource)) return false;
        return Objects.equals(incident, that.incident);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hashCode(resource);
        result = 31 * result + Objects.hashCode(incident);
        return result;
    }
}
