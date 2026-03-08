# Emergency Management System Backend

A Spring Boot REST API for managing emergency incidents, resources, shelters, victims, and response teams.

## Features

- **User Management**: Create, read, update, delete users with roles (Reporter, Coordinator)
- **Incident Management**: Track emergency incidents with status, location, and type
- **Resource Management**: Manage emergency resources with availability tracking
- **Shelter Management**: Track shelter capacity and availability
- **Victim Management**: Record victim information and assign to shelters
- **Response Team Management**: Manage emergency response teams
- **Report Management**: Generate and track incident reports
- **Aid Distribution**: Track aid distribution to victims

## Technology Stack

- **Java 17**
- **Spring Boot 3.2.5**
- **Spring Data JPA**
- **PostgreSQL**
- **Maven**

## Database Schema

The application uses the following tables:
- `users` - User accounts with roles
- `incident` - Emergency incidents
- `response_team` - Emergency response teams
- `team_assignment` - Team assignments to incidents
- `resource` - Emergency resources
- `resource_allocation` - Resource allocation to incidents
- `shelter` - Emergency shelters
- `victim` - Victim information
- `aid_distribution` - Aid distribution records
- `report` - Incident reports

## Setup

### Prerequisites

- Java 17 or higher
- PostgreSQL 12 or higher
- Maven 3.6 or higher

### Database Setup

1. Create a PostgreSQL database named `emergency_management`
2. Update the database credentials in `src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/emergency_management
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Users
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create new user
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user
- `GET /api/users/email/{email}` - Get user by email

### Incidents
- `GET /api/incidents` - Get all incidents
- `GET /api/incidents/{id}` - Get incident by ID
- `POST /api/incidents` - Create new incident
- `PUT /api/incidents/{id}` - Update incident
- `DELETE /api/incidents/{id}` - Delete incident
- `GET /api/incidents/status/{status}` - Get incidents by status
- `GET /api/incidents/type/{type}` - Get incidents by type
- `GET /api/incidents/user/{userId}` - Get incidents by user
- `GET /api/incidents/search` - Search incidents by location or date range

### Resources
- `GET /api/resources` - Get all resources
- `GET /api/resources/{id}` - Get resource by ID
- `POST /api/resources` - Create new resource
- `PUT /api/resources/{id}` - Update resource
- `DELETE /api/resources/{id}` - Delete resource
- `GET /api/resources/type/{type}` - Get resources by type
- `GET /api/resources/status/{status}` - Get resources by status
- `GET /api/resources/available` - Get available resources
- `GET /api/resources/low-stock` - Get low stock resources

### Shelters
- `GET /api/shelters` - Get all shelters
- `GET /api/shelters/{id}` - Get shelter by ID
- `POST /api/shelters` - Create new shelter
- `PUT /api/shelters/{id}` - Update shelter
- `DELETE /api/shelters/{id}` - Delete shelter
- `GET /api/shelters/available` - Get available shelters
- `GET /api/shelters/search?name={name}` - Search shelters by name

### Victims
- `GET /api/victims` - Get all victims
- `GET /api/victims/{id}` - Get victim by ID
- `POST /api/victims` - Create new victim
- `PUT /api/victims/{id}` - Update victim
- `DELETE /api/victims/{id}` - Delete victim
- `GET /api/victims/incident/{incidentId}` - Get victims by incident
- `GET /api/victims/shelter/{shelterId}` - Get victims by shelter
- `GET /api/victims/gender/{gender}` - Get victims by gender
- `GET /api/victims/condition/{condition}` - Get victims by condition
- `GET /api/victims/age-range?minAge={min}&maxAge={max}` - Get victims by age range

### Response Teams
- `GET /api/teams` - Get all teams
- `GET /api/teams/{id}` - Get team by ID
- `POST /api/teams` - Create new team
- `PUT /api/teams/{id}` - Update team
- `DELETE /api/teams/{id}` - Delete team
- `GET /api/teams/type/{type}` - Get teams by type
- `GET /api/teams/name/{teamName}` - Get team by name

### Reports
- `GET /api/reports` - Get all reports
- `GET /api/reports/{id}` - Get report by ID
- `POST /api/reports` - Create new report
- `PUT /api/reports/{id}` - Update report
- `DELETE /api/reports/{id}` - Delete report
- `GET /api/reports/user/{userId}` - Get reports by user
- `GET /api/reports/search` - Search reports by title or date range

## Sample Data

The application includes sample data that will be automatically loaded when the application starts. This includes:
- 4 users (reporters and coordinators)
- 4 incidents (floods and accidents)
- 2 response teams
- 2 resources
- 4 shelters
- 4 victims
- 4 reports
- Team assignments and resource allocations

## Testing

Run the tests using:
```bash
mvn test
```

## Configuration

The application configuration is in `src/main/resources/application.properties`. You can modify:
- Database connection settings
- Server port
- Logging levels
- JPA/Hibernate settings
