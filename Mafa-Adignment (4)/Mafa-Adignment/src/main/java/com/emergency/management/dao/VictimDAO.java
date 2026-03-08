package com.emergency.management.dao;

import com.emergency.management.config.DatabaseConfig;
import com.emergency.management.model.Victim;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VictimDAO {
    
    public List<Victim> getAllVictims() {
        List<Victim> victims = new ArrayList<>();
        String sql = "SELECT victim_id, name, gender, age, condition, incident_id, shelter_id FROM victim ORDER BY victim_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Victim victim = new Victim(
                    rs.getLong("victim_id"),
                    rs.getString("name"),
                    rs.getString("gender"),
                    rs.getInt("age"),
                    rs.getString("condition"),
                    rs.getLong("incident_id"),
                    rs.getLong("shelter_id")
                );
                victims.add(victim);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all victims: " + e.getMessage());
        }
        
        return victims;
    }
    
    public Victim getVictimById(Long victimId) {
        String sql = "SELECT victim_id, name, gender, age, condition, incident_id, shelter_id FROM victim WHERE victim_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, victimId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Victim(
                        rs.getLong("victim_id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("condition"),
                        rs.getLong("incident_id"),
                        rs.getLong("shelter_id")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting victim by ID: " + e.getMessage());
        }
        
        return null;
    }
    
    public Victim createVictim(Victim victim) {
        String sql = "INSERT INTO victim (name, gender, age, condition, incident_id, shelter_id) VALUES (?, ?, ?, ?, ?, ?) RETURNING victim_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, victim.getName());
            stmt.setString(2, victim.getGender());
            stmt.setInt(3, victim.getAge());
            stmt.setString(4, victim.getCondition());
            stmt.setLong(5, victim.getIncidentId());
            stmt.setLong(6, victim.getShelterId());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    victim.setVictimId(rs.getLong("victim_id"));
                    return victim;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating victim: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean updateVictim(Victim victim) {
        String sql = "UPDATE victim SET name = ?, gender = ?, age = ?, condition = ?, incident_id = ?, shelter_id = ? WHERE victim_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, victim.getName());
            stmt.setString(2, victim.getGender());
            stmt.setInt(3, victim.getAge());
            stmt.setString(4, victim.getCondition());
            stmt.setLong(5, victim.getIncidentId());
            stmt.setLong(6, victim.getShelterId());
            stmt.setLong(7, victim.getVictimId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating victim: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean deleteVictim(Long victimId) {
        String sql = "DELETE FROM victim WHERE victim_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, victimId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting victim: " + e.getMessage());
        }
        
        return false;
    }
    
    public List<Victim> getVictimsByIncidentId(Long incidentId) {
        List<Victim> victims = new ArrayList<>();
        String sql = "SELECT victim_id, name, gender, age, condition, incident_id, shelter_id FROM victim WHERE incident_id = ? ORDER BY victim_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, incidentId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Victim victim = new Victim(
                        rs.getLong("victim_id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("condition"),
                        rs.getLong("incident_id"),
                        rs.getLong("shelter_id")
                    );
                    victims.add(victim);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting victims by incident ID: " + e.getMessage());
        }
        
        return victims;
    }
    
    public List<Victim> getVictimsByShelterId(Long shelterId) {
        List<Victim> victims = new ArrayList<>();
        String sql = "SELECT victim_id, name, gender, age, condition, incident_id, shelter_id FROM victim WHERE shelter_id = ? ORDER BY victim_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, shelterId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Victim victim = new Victim(
                        rs.getLong("victim_id"),
                        rs.getString("name"),
                        rs.getString("gender"),
                        rs.getInt("age"),
                        rs.getString("condition"),
                        rs.getLong("incident_id"),
                        rs.getLong("shelter_id")
                    );
                    victims.add(victim);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting victims by shelter ID: " + e.getMessage());
        }
        
        return victims;
    }
}
