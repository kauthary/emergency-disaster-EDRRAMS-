package com.emergency.management.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "team_assignment")
@IdClass(TeamAssignmentId.class)
public class TeamAssignment {
    
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "incident_id", referencedColumnName = "incident_id")
    private Incident incident;
    
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", referencedColumnName = "team_id")
    private ResponseTeam team;
    
    @Column(name = "assigned_time")
    private LocalDateTime assignedTime;
    
    // Constructors
    public TeamAssignment() {}
    
    public TeamAssignment(Incident incident, ResponseTeam team, LocalDateTime assignedTime) {
        this.incident = incident;
        this.team = team;
        this.assignedTime = assignedTime;
    }
    
    // Getters and Setters
    public Incident getIncident() {
        return incident;
    }
    
    public void setIncident(Incident incident) {
        this.incident = incident;
    }
    
    public ResponseTeam getTeam() {
        return team;
    }
    
    public void setTeam(ResponseTeam team) {
        this.team = team;
    }
    
    public LocalDateTime getAssignedTime() {
        return assignedTime;
    }
    
    public void setAssignedTime(LocalDateTime assignedTime) {
        this.assignedTime = assignedTime;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        TeamAssignment that = (TeamAssignment) o;
        
        if (!incident.equals(that.incident)) return false;
        return team.equals(that.team);
    }
    
    @Override
    public int hashCode() {
        int result = incident.hashCode();
        result = 31 * result + team.hashCode();
        return result;
    }
}
