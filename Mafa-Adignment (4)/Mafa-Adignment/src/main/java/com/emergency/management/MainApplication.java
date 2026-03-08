package com.emergency.management;

import com.emergency.management.api.RestApiServer;
import com.emergency.management.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class MainApplication {
    
    public static void main(String[] args) {
        try {
            // Initialize database and create tables
            initializeDatabase();
            
            // Start REST API server
            RestApiServer server = new RestApiServer();
            server.start();
            
        } catch (Exception e) {
            System.err.println("Failed to start application: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void initializeDatabase() {
        System.out.println("Initializing database...");
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Create tables if they don't exist
            createTables(stmt);
            
            // Insert sample data
            insertSampleData(stmt);
            
            System.out.println("Database initialized successfully!");
            
        } catch (SQLException e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
        }
    }
    
    private static void createTables(Statement stmt) throws SQLException {
        System.out.println("Creating tables...");
        
        // Create Users table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS users (
                user_id SERIAL PRIMARY KEY,
                name VARCHAR(100) NOT NULL,
                phone VARCHAR(20),
                email VARCHAR(120) UNIQUE,
                role VARCHAR(50)
            )
        """);
        
        // Create Incident table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS incident (
                incident_id SERIAL PRIMARY KEY,
                title VARCHAR(150) NOT NULL,
                type VARCHAR(50),
                location TEXT,
                datetime TIMESTAMP,
                status VARCHAR(50),
                user_id INT REFERENCES users(user_id) ON DELETE SET NULL
            )
        """);
        
        // Create Resource table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS resource (
                resource_id SERIAL PRIMARY KEY,
                name VARCHAR(120),
                type VARCHAR(50),
                quantity INT CHECK (quantity >= 0),
                status VARCHAR(50)
            )
        """);
        
        // Create Shelter table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS shelter (
                shelter_id SERIAL PRIMARY KEY,
                name VARCHAR(120),
                location TEXT,
                capacity INT CHECK (capacity >= 0)
            )
        """);
        
        // Create Victim table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS victim (
                victim_id SERIAL PRIMARY KEY,
                name VARCHAR(120),
                gender VARCHAR(10),
                age INT CHECK (age >= 0),
                condition TEXT,
                incident_id INT REFERENCES incident(incident_id) ON DELETE SET NULL,
                shelter_id INT REFERENCES shelter(shelter_id) ON DELETE SET NULL
            )
        """);
        
        // Create Response Team table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS response_team (
                team_id SERIAL PRIMARY KEY,
                team_name VARCHAR(120),
                contact VARCHAR(50),
                type VARCHAR(50)
            )
        """);
        
        // Create Team Assignment table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS team_assignment (
                incident_id INT REFERENCES incident(incident_id) ON DELETE CASCADE,
                team_id INT REFERENCES response_team(team_id) ON DELETE CASCADE,
                assigned_time TIMESTAMP,
                PRIMARY KEY (incident_id, team_id)
            )
        """);
        
        // Create Resource Allocation table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS resource_allocation (
                resource_id INT REFERENCES resource(resource_id) ON DELETE CASCADE,
                incident_id INT REFERENCES incident(incident_id) ON DELETE CASCADE,
                quantity_allocated INT CHECK (quantity_allocated > 0),
                PRIMARY KEY (resource_id, incident_id)
            )
        """);
        
        // Create Report table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS report (
                report_id SERIAL PRIMARY KEY,
                user_id INT REFERENCES users(user_id) ON DELETE SET NULL,
                title VARCHAR(150),
                description TEXT,
                date_created TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        """);
        
        // Create Aid Distribution table
        stmt.execute("""
            CREATE TABLE IF NOT EXISTS aid_distribution (
                aid_id SERIAL PRIMARY KEY,
                victim_id INT REFERENCES victim(victim_id) ON DELETE CASCADE,
                resource_id INT REFERENCES resource(resource_id) ON DELETE CASCADE,
                shelter_id INT REFERENCES shelter(shelter_id) ON DELETE CASCADE,
                quantity INT CHECK (quantity > 0),
                date_given TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
        """);
        
        System.out.println("Tables created successfully!");
    }
    
    private static void insertSampleData(Statement stmt) throws SQLException {
        System.out.println("Inserting sample data...");
        
        // Clear existing data
        stmt.execute("TRUNCATE TABLE aid_distribution, resource_allocation, team_assignment, victim, report, response_team, resource, shelter, incident, users RESTART IDENTITY CASCADE");
        
        // Insert Users
        stmt.execute("""
            INSERT INTO users (name, phone, email, role) VALUES
            ('Ali Hassan','0779524117','ali12@gmail.com','Reporter'),
            ('Sara Mohamed','077854123','sara04@gmail.com','Coordinator'),
            ('Ishaq Simai','0777915461','sir.isaacpandu@gmail.com','Reporter'),
            ('Mohammed Aziz','0773837004','eddysimai@gmail.com','Coordinator')
        """);
        
        // Insert Incidents
        stmt.execute("""
            INSERT INTO incident (title,type,location,datetime,status,user_id) VALUES
            ('Flood in Kijitonyama','Flood','Dar es Salaam',CURRENT_TIMESTAMP,'Active',1),
            ('Road Accident','Accident','Morogoro Road',CURRENT_TIMESTAMP,'Resolved',2),
            ('Flood in Kwerekwe','Flood','Mjini magharibi',CURRENT_TIMESTAMP,'Active',3),
            ('Road Accident','Accident','Mwera',CURRENT_TIMESTAMP,'Resolved',4)
        """);
        
        // Insert Response Teams
        stmt.execute("""
            INSERT INTO response_team (team_name,contact,type) VALUES
            ('Fire Rescue Unit','114','Firefighters'),
            ('Medical Emergency Team','190','Medical')
        """);
        
        // Insert Resources
        stmt.execute("""
            INSERT INTO resource (name,type,quantity,status) VALUES
            ('Water Pump','Equipment',5,'Available'),
            ('First Aid Kit','Medical',20,'Available')
        """);
        
        // Insert Shelters
        stmt.execute("""
            INSERT INTO shelter (name,location,capacity) VALUES
            ('Nyerere Sec School','Kijichi',200),
            ('Lumumba Hospital','Mjini',150),
            ('Mkwerekwe School','Kwerekwe',200),
            ('Mwera Hospital','Mwera',150)
        """);
        
        // Insert Victims
        stmt.execute("""
            INSERT INTO victim (name,gender,age,condition,incident_id,shelter_id) VALUES
            ('John Musa','Male',34,'Injured',1,1),
            ('Asha Juma','Female',28,'Stable',2,2),
            ('Ali Musa','Male',34,'Injured',3,3),
            ('Asha Khamis','Female',28,'Stable',4,4)
        """);
        
        // Insert Reports
        stmt.execute("""
            INSERT INTO report (user_id,title,description) VALUES
            (1,'Flood Situation Report','Flood level rising'),
            (2,'Accident Report','Two vehicles involved'),
            (3,'Kwerekwe Flood Report','Water rising rapidly'),
            (4,'Mwera Accident','Emergency handled')
        """);
        
        // Insert Team Assignments
        stmt.execute("""
            INSERT INTO team_assignment (incident_id, team_id, assigned_time) VALUES
            (1, 1, CURRENT_TIMESTAMP),
            (2, 2, CURRENT_TIMESTAMP),
            (3, 1, CURRENT_TIMESTAMP),
            (4, 2, CURRENT_TIMESTAMP)
        """);
        
        // Insert Resource Allocations
        stmt.execute("""
            INSERT INTO resource_allocation (resource_id, incident_id, quantity_allocated) VALUES
            (1, 1, 2),
            (2, 2, 5),
            (1, 3, 1),
            (2, 4, 3)
        """);
        
        // Insert Aid Distributions
        stmt.execute("""
            INSERT INTO aid_distribution (victim_id, resource_id, shelter_id, quantity, date_given) VALUES
            (1, 2, 1, 1, CURRENT_TIMESTAMP),
            (2, 2, 2, 2, CURRENT_TIMESTAMP),
            (3, 2, 3, 1, CURRENT_TIMESTAMP),
            (4, 2, 4, 2, CURRENT_TIMESTAMP)
        """);
        
        System.out.println("Sample data inserted successfully!");
    }
}
