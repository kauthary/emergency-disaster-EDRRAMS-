package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "response_team")
public class ResponseTeam {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "team_id")
    private Long teamId;
    
    @Size(max = 120, message = "Team name must not exceed 120 characters")
    @Column(name = "team_name")
    private String teamName;
    
    @Size(max = 50, message = "Contact must not exceed 50 characters")
    @Column(name = "contact")
    private String contact;
    
    @Size(max = 50, message = "Type must not exceed 50 characters")
    @Column(name = "type")
    private String type;
    
    // Constructors
    public ResponseTeam() {}
    
    public ResponseTeam(String teamName, String contact, String type) {
        this.teamName = teamName;
        this.contact = contact;
        this.type = type;
    }
    
    // Getters and Setters
    public Long getTeamId() {
        return teamId;
    }
    
    public void setTeamId(Long teamId) {
        this.teamId = teamId;
    }
    
    public String getTeamName() {
        return teamName;
    }
    
    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
    
    public String getContact() {
        return contact;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
}
