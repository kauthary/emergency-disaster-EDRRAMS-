package com.emergency.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "resource")
public class Resource {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "resource_id")
    private Long resourceId;
    
    @Size(max = 120, message = "Name must not exceed 120 characters")
    @Column(name = "name")
    private String name;
    
    @Size(max = 50, message = "Type must not exceed 50 characters")
    @Column(name = "type")
    private String type;
    
    @Min(value = 0, message = "Quantity must be non-negative")
    @Column(name = "quantity")
    private Integer quantity;
    
    @Size(max = 50, message = "Status must not exceed 50 characters")
    @Column(name = "status")
    private String status;
    
    // Constructors
    public Resource() {}
    
    public Resource(String name, String type, Integer quantity, String status) {
        this.name = name;
        this.type = type;
        this.quantity = quantity;
        this.status = status;
    }
    
    // Getters and Setters
    public Long getResourceId() {
        return resourceId;
    }
    
    public void setResourceId(Long resourceId) {
        this.resourceId = resourceId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
}
