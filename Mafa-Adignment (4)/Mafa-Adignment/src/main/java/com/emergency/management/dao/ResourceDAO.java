package com.emergency.management.dao;

import com.emergency.management.config.DatabaseConfig;
import com.emergency.management.model.Resource;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResourceDAO {
    
    public List<Resource> getAllResources() {
        List<Resource> resources = new ArrayList<>();
        String sql = "SELECT resource_id, name, type, quantity, status FROM resource ORDER BY resource_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Resource resource = new Resource(
                    rs.getLong("resource_id"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getInt("quantity"),
                    rs.getString("status")
                );
                resources.add(resource);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all resources: " + e.getMessage());
        }
        
        return resources;
    }
    
    public Resource getResourceById(Long resourceId) {
        String sql = "SELECT resource_id, name, type, quantity, status FROM resource WHERE resource_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, resourceId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Resource(
                        rs.getLong("resource_id"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getInt("quantity"),
                        rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting resource by ID: " + e.getMessage());
        }
        
        return null;
    }
    
    public Resource createResource(Resource resource) {
        String sql = "INSERT INTO resource (name, type, quantity, status) VALUES (?, ?, ?, ?) RETURNING resource_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, resource.getName());
            stmt.setString(2, resource.getType());
            stmt.setInt(3, resource.getQuantity());
            stmt.setString(4, resource.getStatus());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    resource.setResourceId(rs.getLong("resource_id"));
                    return resource;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating resource: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean updateResource(Resource resource) {
        String sql = "UPDATE resource SET name = ?, type = ?, quantity = ?, status = ? WHERE resource_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, resource.getName());
            stmt.setString(2, resource.getType());
            stmt.setInt(3, resource.getQuantity());
            stmt.setString(4, resource.getStatus());
            stmt.setLong(5, resource.getResourceId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating resource: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean deleteResource(Long resourceId) {
        String sql = "DELETE FROM resource WHERE resource_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, resourceId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting resource: " + e.getMessage());
        }
        
        return false;
    }
    
    public List<Resource> getAvailableResources() {
        List<Resource> resources = new ArrayList<>();
        String sql = "SELECT resource_id, name, type, quantity, status FROM resource WHERE quantity > 0 AND status = 'Available' ORDER BY resource_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Resource resource = new Resource(
                    rs.getLong("resource_id"),
                    rs.getString("name"),
                    rs.getString("type"),
                    rs.getInt("quantity"),
                    rs.getString("status")
                );
                resources.add(resource);
            }
        } catch (SQLException e) {
            System.err.println("Error getting available resources: " + e.getMessage());
        }
        
        return resources;
    }
}
