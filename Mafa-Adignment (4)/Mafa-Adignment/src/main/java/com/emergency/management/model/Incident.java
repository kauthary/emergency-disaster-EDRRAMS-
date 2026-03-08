package com.emergency.management.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;

public class Incident {
    
    @JsonProperty("incident_id")
    private Long incidentId;
    
    @JsonProperty("title")
    private String title;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("location")
    private String location;
    
    @JsonProperty("datetime")
    private LocalDateTime datetime;
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("user_id")
    private Long userId;
    
    public Incident() {}
    
    public Incident(Long incidentId, String title, String type, String location, 
                   LocalDateTime datetime, String status, Long userId) {
        this.incidentId = incidentId;
        this.title = title;
        this.type = type;
        this.location = location;
        this.datetime = datetime;
        this.status = status;
        this.userId = userId;
    }
    
    public Long getIncidentId() { return incidentId; }
    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public LocalDateTime getDatetime() { return datetime; }
    public void setDatetime(LocalDateTime datetime) { this.datetime = datetime; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    @Override
    public String toString() {
        return "Incident{" +
                "incidentId=" + incidentId +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", location='" + location + '\'' +
                ", datetime=" + datetime +
                ", status='" + status + '\'' +
                ", userId=" + userId +
                '}';
    }
}
