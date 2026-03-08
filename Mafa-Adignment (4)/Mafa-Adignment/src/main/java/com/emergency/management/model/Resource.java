package com.emergency.management.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Resource {
    
    @JsonProperty("resource_id")
    private Long resourceId;
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("type")
    private String type;
    
    @JsonProperty("quantity")
    private Integer quantity;
    
    @JsonProperty("status")
    private String status;
    
    public Resource() {}
    
    public Resource(Long resourceId, String name, String type, Integer quantity, String status) {
        this.resourceId = resourceId;
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.status = status;
    }
    
    public Long getResourceId() { return resourceId; }
    public void setResourceId(Long resourceId) { this.resourceId = resourceId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return "Resource{" +
                "resourceId=" + resourceId +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", quantity=" + quantity +
                ", status='" + status + '\'' +
                '}';
    }
}
