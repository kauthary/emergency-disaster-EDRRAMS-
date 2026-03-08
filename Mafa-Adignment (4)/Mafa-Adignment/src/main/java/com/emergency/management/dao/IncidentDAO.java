package com.emergency.management.dao;

import com.emergency.management.config.DatabaseConfig;
import com.emergency.management.model.Incident;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class IncidentDAO {
    
    public List<Incident> getAllIncidents() {
        List<Incident> incidents = new ArrayList<>();
        String sql = "SELECT incident_id, title, type, location, datetime, status, user_id FROM incident ORDER BY incident_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Incident incident = new Incident(
                    rs.getLong("incident_id"),
                    rs.getString("title"),
                    rs.getString("type"),
                    rs.getString("location"),
                    rs.getTimestamp("datetime").toLocalDateTime(),
                    rs.getString("status"),
                    rs.getLong("user_id")
                );
                incidents.add(incident);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all incidents: " + e.getMessage());
        }
        
        return incidents;
    }
    
    public Incident getIncidentById(Long incidentId) {
        String sql = "SELECT incident_id, title, type, location, datetime, status, user_id FROM incident WHERE incident_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, incidentId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Incident(
                        rs.getLong("incident_id"),
                        rs.getString("title"),
                        rs.getString("type"),
                        rs.getString("location"),
                        rs.getTimestamp("datetime").toLocalDateTime(),
                        rs.getString("status"),
                        rs.getLong("user_id")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting incident by ID: " + e.getMessage());
        }
        
        return null;
    }
    
    public Incident createIncident(Incident incident) {
        String sql = "INSERT INTO incident (title, type, location, datetime, status, user_id) VALUES (?, ?, ?, ?, ?, ?) RETURNING incident_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, incident.getTitle());
            stmt.setString(2, incident.getType());
            stmt.setString(3, incident.getLocation());
            stmt.setTimestamp(4, Timestamp.valueOf(incident.getDatetime()));
            stmt.setString(5, incident.getStatus());
            stmt.setLong(6, incident.getUserId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    incident.setIncidentId(rs.getLong("incident_id"));
                    return incident;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating incident: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean updateIncident(Incident incident) {
        String sql = "UPDATE incident SET title = ?, type = ?, location = ?, datetime = ?, status = ?, user_id = ? WHERE incident_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, incident.getTitle());
            stmt.setString(2, incident.getType());
            stmt.setString(3, incident.getLocation());
            stmt.setTimestamp(4, Timestamp.valueOf(incident.getDatetime()));
            stmt.setString(5, incident.getStatus());
            stmt.setLong(6, incident.getUserId());
            stmt.setLong(7, incident.getIncidentId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating incident: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean deleteIncident(Long incidentId) {
        String sql = "DELETE FROM incident WHERE incident_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, incidentId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting incident: " + e.getMessage());
        }
        
        return false;
    }
    
    public List<Incident> getIncidentsByStatus(String status) {
        List<Incident> incidents = new ArrayList<>();
        String sql = "SELECT incident_id, title, type, location, datetime, status, user_id FROM incident WHERE status = ? ORDER BY incident_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, status);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Incident incident = new Incident(
                        rs.getLong("incident_id"),
                        rs.getString("title"),
                        rs.getString("type"),
                        rs.getString("location"),
                        rs.getTimestamp("datetime").toLocalDateTime(),
                        rs.getString("status"),
                        rs.getLong("user_id")
                    );
                    incidents.add(incident);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting incidents by status: " + e.getMessage());
        }
        
        return incidents;
    }
    
    public List<Incident> getIncidentsByUserId(Long userId) {
        List<Incident> incidents = new ArrayList<>();
        String sql = "SELECT incident_id, title, type, location, datetime, status, user_id FROM incident WHERE user_id = ? ORDER BY incident_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, userId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Incident incident = new Incident(
                        rs.getLong("incident_id"),
                        rs.getString("title"),
                        rs.getString("type"),
                        rs.getString("location"),
                        rs.getTimestamp("datetime").toLocalDateTime(),
                        rs.getString("status"),
                        rs.getLong("user_id")
                    );
                    incidents.add(incident);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting incidents by user ID: " + e.getMessage());
        }
        
        return incidents;
    }
}
