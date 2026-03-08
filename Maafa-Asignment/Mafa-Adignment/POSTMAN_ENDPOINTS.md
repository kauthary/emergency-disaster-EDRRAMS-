# Emergency Management System - Postman Endpoints

## Base URL
```
http://localhost:8080/api
```

## Users
- **GET** `/users` - Get all users
- **GET** `/users/{id}` - Get user by ID
- **POST** `/users` - Create new user
  ```json
  {
    "name": "John Doe",
    "phone": "0712345678",
    "email": "john@example.com",
    "role": "Reporter"
  }
  ```
- **PUT** `/users/{id}` - Update user
- **DELETE** `/users/{id}` - Delete user
- **GET** `/users/email/{email}` - Get user by email

## Incidents
- **GET** `/incidents` - Get all incidents
- **GET** `/incidents/{id}` - Get incident by ID
- **POST** `/incidents` - Create new incident
  ```json
  {
    "title": "Flood in City Center",
    "type": "Flood",
    "location": "Dar es Salaam",
    "status": "Active",
    "user": {
      "userId": 1
    }
  }
  ```
- **PUT** `/incidents/{id}` - Update incident
- **DELETE** `/incidents/{id}` - Delete incident
- **GET** `/incidents/status/{status}` - Get incidents by status (Active/Resolved)
- **GET** `/incidents/type/{type}` - Get incidents by type (Flood/Accident)
- **GET** `/incidents/user/{userId}` - Get incidents by user ID
- **GET** `/incidents/search?location=Dar&startDate=2026-03-01T00:00:00&endDate=2026-03-31T23:59:59` - Search incidents

## Resources
- **GET** `/resources` - Get all resources
- **GET** `/resources/{id}` - Get resource by ID
- **POST** `/resources` - Create new resource
  ```json
  {
    "name": "Water Pump",
    "type": "Equipment",
    "quantity": 10,
    "status": "Available"
  }
  ```
- **PUT** `/resources/{id}` - Update resource
- **DELETE** `/resources/{id}` - Delete resource
- **GET** `/resources/type/{type}` - Get resources by type
- **GET** `/resources/status/{status}` - Get resources by status
- **GET** `/resources/available` - Get available resources
- **GET** `/resources/low-stock` - Get low stock resources

## Shelters
- **GET** `/shelters` - Get all shelters
- **GET** `/shelters/{id}` - Get shelter by ID
- **POST** `/shelters` - Create new shelter
  ```json
  {
    "name": "Emergency Shelter",
    "location": "City Center",
    "capacity": 200
  }
  ```
- **PUT** `/shelters/{id}` - Update shelter
- **DELETE** `/shelters/{id}` - Delete shelter
- **GET** `/shelters/available` - Get available shelters
- **GET** `/shelters/search?name=Emergency` - Search shelters by name

## Victims
- **GET** `/victims` - Get all victims
- **GET** `/victims/{id}` - Get victim by ID
- **POST** `/victims` - Create new victim
  ```json
  {
    "name": "Jane Smith",
    "gender": "Female",
    "age": 25,
    "condition": "Stable",
    "incident": {
      "incidentId": 1
    },
    "shelter": {
      "shelterId": 1
    }
  }
  ```
- **PUT** `/victims/{id}` - Update victim
- **DELETE** `/victims/{id}` - Delete victim
- **GET** `/victims/incident/{incidentId}` - Get victims by incident
- **GET** `/victims/shelter/{shelterId}` - Get victims by shelter
- **GET** `/victims/gender/{gender}` - Get victims by gender
- **GET** `/victims/condition/{condition}` - Get victims by condition
- **GET** `/victims/age-range?minAge=20&maxAge=40` - Get victims by age range

## Response Teams
- **GET** `/teams` - Get all teams
- **GET** `/teams/{id}` - Get team by ID
- **POST** `/teams` - Create new team
  ```json
  {
    "teamName": "Fire Rescue Unit",
    "contact": "114",
    "type": "Firefighters"
  }
  ```
- **PUT** `/teams/{id}` - Update team
- **DELETE** `/teams/{id}` - Delete team
- **GET** `/teams/type/{type}` - Get teams by type
- **GET** `/teams/name/{teamName}` - Get team by name

## Reports
- **GET** `/reports` - Get all reports
- **GET** `/reports/{id}` - Get report by ID
- **POST** `/reports` - Create new report
  ```json
  {
    "user": {
      "userId": 1
    },
    "title": "Emergency Report",
    "description": "Detailed description of the incident"
  }
  ```
- **PUT** `/reports/{id}` - Update report
- **DELETE** `/reports/{id}` - Delete report
- **GET** `/reports/user/{userId}` - Get reports by user
- **GET** `/reports/search?title=Emergency&startDate=2026-03-01T00:00:00&endDate=2026-03-31T23:59:59` - Search reports

## Sample Test Workflow

### 1. Test Basic Connection
```
GET http://localhost:8080/api/users
```

### 2. Create a New User
```
POST http://localhost:8080/api/users
Content-Type: application/json

{
  "name": "Test User",
  "phone": "0712345678",
  "email": "test@example.com",
  "role": "Reporter"
}
```

### 3. Create an Incident
```
POST http://localhost:8080/api/incidents
Content-Type: application/json

{
  "title": "Test Flood",
  "type": "Flood",
  "location": "Test Location",
  "status": "Active",
  "user": {
    "userId": 1
  }
}
```

### 4. Create a Victim
```
POST http://localhost:8080/api/victims
Content-Type: application/json

{
  "name": "Test Victim",
  "gender": "Male",
  "age": 30,
  "condition": "Stable",
  "incident": {
    "incidentId": 1
  }
}
```

## Headers to Use
- **Content-Type**: `application/json`
- **Accept**: `application/json`

## Sample Data
The application comes with pre-loaded sample data including:
- 4 users (ID: 1-4)
- 4 incidents (ID: 1-4)
- 2 response teams
- 2 resources
- 4 shelters
- 4 victims
- 4 reports

You can use these IDs for testing relationships between entities.
