# Emergency Management System - Plain Java + PostgreSQL

A complete REST API implementation using plain Java with PostgreSQL database connection.

## Features

- **Plain Java Implementation** - No Spring Boot dependencies
- **PostgreSQL Database** - Direct JDBC connection
- **REST API** - Built with Java's built-in HTTP server
- **JSON Support** - Jackson for JSON serialization/deserialization
- **CRUD Operations** - Full Create, Read, Update, Delete for all entities
- **Sample Data** - Pre-populated with test data

## Technology Stack

- **Java 17**
- **PostgreSQL** - Direct JDBC connection
- **Jackson** - JSON processing
- **Java HTTP Server** - Built-in com.sun.net.httpserver

## Project Structure

```
src/main/java/com/emergency/management/
├── MainApplication.java          # Main application entry point
├── config/
│   └── DatabaseConfig.java     # Database connection configuration
├── model/                     # Data model classes
│   ├── User.java
│   ├── Incident.java
│   ├── Resource.java
│   ├── Shelter.java
│   └── Victim.java
├── dao/                       # Data Access Objects
│   ├── UserDAO.java
│   ├── IncidentDAO.java
│   ├── ResourceDAO.java
│   ├── ShelterDAO.java
│   └── VictimDAO.java
└── api/
    └── RestApiServer.java       # REST API server
```

## Setup

### Prerequisites

- Java 17 or higher
- PostgreSQL 12 or higher
- Maven 3.6 or higher

### Database Setup

1. Create a PostgreSQL database named `emergency_management`
2. Update database credentials in `DatabaseConfig.java` if needed:
   ```java
   private static final String URL = "jdbc:postgresql://localhost:5432/emergency_management";
   private static final String USERNAME = "postgres";
   private static final String PASSWORD = "$haady@2024";
   ```

### Running the Application

1. Compile the project:
```bash
mvn clean compile
```

2. Run the application:
```bash
mvn exec:java -Dexec.mainClass="com.emergency.management.MainApplication"
```

## API Endpoints

### Users
- `GET /api/users` - Get all users
- `POST /api/users` - Create new user
- `GET /api/users/{id}` - Get user by ID

### Incidents
- `GET /api/incidents` - Get all incidents
- `POST /api/incidents` - Create new incident
- `GET /api/incidents/{id}` - Get incident by ID
- `GET /api/incidents/user/{userId}` - Get incidents by user
- `GET /api/incidents/status/{status}` - Get incidents by status

### Resources
- `GET /api/resources` - Get all resources
- `GET /api/resources/{id}` - Get resource by ID
- `GET /api/resources/available` - Get available resources

### Shelters
- `GET /api/shelters` - Get all shelters
- `GET /api/shelters/{id}` - Get shelter by ID

### Victims
- `GET /api/victims` - Get all victims
- `GET /api/victims/{id}` - Get victim by ID
- `GET /api/victims/incident/{incidentId}` - Get victims by incident
- `GET /api/victims/shelter/{shelterId}` - Get victims by shelter

## Sample API Usage

### Create a New User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "phone": "0712345678",
    "email": "john@example.com",
    "role": "Reporter"
  }'
```

### Get All Users
```bash
curl http://localhost:8080/api/users
```

### Create a New Incident
```bash
curl -X POST http://localhost:8080/api/incidents \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Flood",
    "type": "Flood",
    "location": "Test Location",
    "status": "Active",
    "user_id": 1
  }'
```

### Get Available Resources
```bash
curl http://localhost:8080/api/resources/available
```

## Sample Data

The application automatically creates and populates the database with sample data:

**Users (4 records):**
- Ali Hassan (Reporter)
- Sara Mohamed (Coordinator)
- Ishaq Simai (Reporter)
- Mohammed Aziz (Coordinator)

**Incidents (4 records):**
- Flood in Kijitonyama (Active)
- Road Accident (Resolved)
- Flood in Kwerekwe (Active)
- Road Accident (Resolved)

**Resources (2 records):**
- Water Pump (5 available)
- First Aid Kit (20 available)

**Shelters (4 records):**
- Nyerere Sec School (capacity: 200)
- Lumumba Hospital (capacity: 150)
- Mkwerekwe School (capacity: 200)
- Mwera Hospital (capacity: 150)

**Victims (4 records):**
- John Musa (Male, 34, Injured)
- Asha Juma (Female, 28, Stable)
- Ali Musa (Male, 34, Injured)
- Asha Khamis (Female, 28, Stable)

## Response Format

All API responses are in JSON format:
- **Success**: HTTP 200 with JSON data
- **Created**: HTTP 201 with created resource JSON
- **Not Found**: HTTP 404 with error message
- **Bad Request**: HTTP 400 with error message
- **Method Not Allowed**: HTTP 405 with error message

## CORS Support

The API includes CORS headers to allow cross-origin requests:
```
Access-Control-Allow-Origin: *
Content-Type: application/json
```

## Database Schema

The application creates the following tables:
- `users` - User accounts and roles
- `incident` - Emergency incidents
- `resource` - Emergency resources
- `shelter` - Emergency shelters
- `victim` - Victim information
- `response_team` - Response teams
- `team_assignment` - Team assignments to incidents
- `resource_allocation` - Resource allocations to incidents
- `report` - Incident reports
- `aid_distribution` - Aid distribution records

## Benefits of Plain Java Implementation

- **No Framework Dependencies** - Pure Java implementation
- **Full Control** - Complete control over HTTP handling
- **Lightweight** - Minimal dependencies
- **Fast Startup** - No framework initialization overhead
- **Easy to Understand** - Clear separation of concerns
- **Portable** - Can run anywhere Java 17 is available
