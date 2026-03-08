package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "incident")
public class Incident {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "incident_id")
    private Long incidentId;
    
    @NotBlank(message = "Title is required")
    @Size(max = 150, message = "Title must not exceed 150 characters")
    @Column(name = "title", nullable = false)
    private String title;
    
    @Size(max = 50, message = "Type must not exceed 50 characters")
    @Column(name = "type")
    private String type;
    
    @Column(name = "location", columnDefinition = "TEXT")
    private String location;
    
    @Column(name = "datetime")
    private LocalDateTime datetime;
    
    @Size(max = 50, message = "Status must not exceed 50 characters")
    @Column(name = "status")
    private String status;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "user_id")
    private User user;
    
    // Constructors
    public Incident() {}
    
    public Incident(String title, String type, String location, LocalDateTime datetime, String status, User user) {
        this.title = title;
        this.type = type;
        this.location = location;
        this.datetime = datetime;
        this.status = status;
        this.user = user;
    }
    
    // Getters and Setters
    public Long getIncidentId() {
        return incidentId;
    }
    
    public void setIncidentId(Long incidentId) {
        this.incidentId = incidentId;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    public LocalDateTime getDatetime() {
        return datetime;
    }
    
    public void setDatetime(LocalDateTime datetime) {
        this.datetime = datetime;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
}
