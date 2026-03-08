package com.emergency.management.entity;

import java.io.Serializable;
import java.util.Objects;

public class TeamAssignmentId implements Serializable {
    
    private Long incident;
    private Long team;
    
    public TeamAssignmentId() {}
    
    public TeamAssignmentId(Long incident, Long team) {
        this.incident = incident;
        this.team = team;
    }
    
    public Long getIncident() {
        return incident;
    }
    
    public void setIncident(Long incident) {
        this.incident = incident;
    }
    
    public Long getTeam() {
        return team;
    }
    
    public void setTeam(Long team) {
        this.team = team;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        TeamAssignmentId that = (TeamAssignmentId) o;
        
        if (!Objects.equals(incident, that.incident)) return false;
        return Objects.equals(team, that.team);
    }
    
    @Override
    public int hashCode() {
        int result = Objects.hashCode(incident);
        result = 31 * result + Objects.hashCode(team);
        return result;
    }
}
