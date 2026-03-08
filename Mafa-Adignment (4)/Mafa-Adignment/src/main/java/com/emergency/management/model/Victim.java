package com.emergency.management.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Victim {
    
    @JsonProperty("victim_id")
    private Long victimId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("gender")
    private String gender;
    
    @JsonProperty("age")
    private Integer age;
    
    @JsonProperty("condition")
    private String condition;
    
    @JsonProperty("incident_id")
    private Long incidentId;
    
    @JsonProperty("shelter_id")
    private Long shelterId;
    
    public Victim() {}
    
    public Victim(Long victimId, String name, String gender, Integer age, 
                 String condition, Long incidentId, Long shelterId) {
        this.victimId = victimId;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.condition = condition;
        this.incidentId = incidentId;
        this.shelterId = shelterId;
    }
    
    public Long getVictimId() { return victimId; }
    public void setVictimId(Long victimId) { this.victimId = victimId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    
    public String getCondition() { return condition; }
    public void setCondition(String condition) { this.condition = condition; }
    
    public Long getIncidentId() { return incidentId; }
    public void setIncidentId(Long incidentId) { this.incidentId = incidentId; }
    
    public Long getShelterId() { return shelterId; }
    public void setShelterId(Long shelterId) { this.shelterId = shelterId; }
    
    @Override
    public String toString() {
        return "Victim{" +
                "victimId=" + victimId +
                ", name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", age=" + age +
                ", condition='" + condition + '\'' +
                ", incidentId=" + incidentId +
                ", shelterId=" + shelterId +
                '}';
    }
}
