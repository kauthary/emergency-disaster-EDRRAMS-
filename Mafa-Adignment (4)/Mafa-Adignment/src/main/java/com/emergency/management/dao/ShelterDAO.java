package com.emergency.management.dao;

import com.emergency.management.config.DatabaseConfig;
import com.emergency.management.model.Shelter;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ShelterDAO {
    
    public List<Shelter> getAllShelters() {
        List<Shelter> shelters = new ArrayList<>();
        String sql = "SELECT shelter_id, name, location, capacity FROM shelter ORDER BY shelter_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                Shelter shelter = new Shelter(
                    rs.getLong("shelter_id"),
                    rs.getString("name"),
                    rs.getString("location"),
                    rs.getInt("capacity")
                );
                shelters.add(shelter);
            }
        } catch (SQLException e) {
            System.err.println("Error getting all shelters: " + e.getMessage());
        }
        
        return shelters;
    }
    
    public Shelter getShelterById(Long shelterId) {
        String sql = "SELECT shelter_id, name, location, capacity FROM shelter WHERE shelter_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, shelterId);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Shelter(
                        rs.getLong("shelter_id"),
                        rs.getString("name"),
                        rs.getString("location"),
                        rs.getInt("capacity")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error getting shelter by ID: " + e.getMessage());
        }
        
        return null;
    }
    
    public Shelter createShelter(Shelter shelter) {
        String sql = "INSERT INTO shelter (name, location, capacity) VALUES (?, ?, ?) RETURNING shelter_id";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, shelter.getName());
            stmt.setString(2, shelter.getLocation());
            stmt.setInt(3, shelter.getCapacity());
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    shelter.setShelterId(rs.getLong("shelter_id"));
                    return shelter;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating shelter: " + e.getMessage());
        }
        
        return null;
    }
    
    public boolean updateShelter(Shelter shelter) {
        String sql = "UPDATE shelter SET name = ?, location = ?, capacity = ? WHERE shelter_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, shelter.getName());
            stmt.setString(2, shelter.getLocation());
            stmt.setInt(3, shelter.getCapacity());
            stmt.setLong(4, shelter.getShelterId());
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error updating shelter: " + e.getMessage());
        }
        
        return false;
    }
    
    public boolean deleteShelter(Long shelterId) {
        String sql = "DELETE FROM shelter WHERE shelter_id = ?";
        
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, shelterId);
            
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting shelter: " + e.getMessage());
        }
        
        return false;
    }
}
