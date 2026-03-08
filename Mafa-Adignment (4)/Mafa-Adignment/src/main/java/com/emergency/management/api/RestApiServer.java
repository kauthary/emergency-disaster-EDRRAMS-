package com.emergency.management.api;

import com.emergency.management.dao.*;
import com.emergency.management.model.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.Scanner;

public class RestApiServer {
    
    private static final int PORT = 8080;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final UserDAO userDAO = new UserDAO();
    private final IncidentDAO incidentDAO = new IncidentDAO();
    private final ResourceDAO resourceDAO = new ResourceDAO();
    private final ShelterDAO shelterDAO = new ShelterDAO();
    private final VictimDAO victimDAO = new VictimDAO();
    
    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        server.createContext("/api/users", new UsersHandler());
        server.createContext("/api/users/", new UserByIdHandler());
        server.createContext("/api/incidents", new IncidentsHandler());
        server.createContext("/api/incidents/", new IncidentByIdHandler());
        server.createContext("/api/incidents/user/", new IncidentsByUserHandler());
        server.createContext("/api/incidents/status/", new IncidentsByStatusHandler());
        server.createContext("/api/resources", new ResourcesHandler());
        server.createContext("/api/resources/", new ResourceByIdHandler());
        server.createContext("/api/resources/available", new AvailableResourcesHandler());
        server.createContext("/api/shelters", new SheltersHandler());
        server.createContext("/api/shelters/", new ShelterByIdHandler());
        server.createContext("/api/victims", new VictimsHandler());
        server.createContext("/api/victims/", new VictimByIdHandler());
        server.createContext("/api/victims/incident/", new VictimsByIncidentHandler());
        server.createContext("/api/victims/shelter/", new VictimsByShelterHandler());
        
        server.setExecutor(Executors.newCachedThreadPool());
        server.start();
        
        System.out.println("Emergency Management System API Server started on port " + PORT);
        System.out.println("Available endpoints:");
        System.out.println("  GET    /api/users");
        System.out.println("  POST   /api/users");
        System.out.println("  GET    /api/incidents");
        System.out.println("  POST   /api/incidents");
        System.out.println("  GET    /api/resources");
        System.out.println("  GET    /api/shelters");
        System.out.println("  GET    /api/victims");
    }
    
    private class UsersHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<User> users = userDAO.getAllUsers();
                sendResponse(exchange, 200, objectMapper.writeValueAsString(users));
            } else if ("POST".equals(exchange.getRequestMethod())) {
                String requestBody = new Scanner(exchange.getRequestBody()).useDelimiter("\\A").next();
                User user = objectMapper.readValue(requestBody, User.class);
                User createdUser = userDAO.createUser(user);
                if (createdUser != null) {
                    sendResponse(exchange, 201, objectMapper.writeValueAsString(createdUser));
                } else {
                    sendResponse(exchange, 400, "{\"error\": \"Failed to create user\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class UserByIdHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/users/\\d+")) {
                Long userId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                User user = userDAO.getUserById(userId);
                if (user != null) {
                    sendResponse(exchange, 200, objectMapper.writeValueAsString(user));
                } else {
                    sendResponse(exchange, 404, "{\"error\": \"User not found\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class IncidentsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<Incident> incidents = incidentDAO.getAllIncidents();
                sendResponse(exchange, 200, objectMapper.writeValueAsString(incidents));
            } else if ("POST".equals(exchange.getRequestMethod())) {
                String requestBody = new Scanner(exchange.getRequestBody()).useDelimiter("\\A").next();
                Incident incident = objectMapper.readValue(requestBody, Incident.class);
                Incident createdIncident = incidentDAO.createIncident(incident);
                if (createdIncident != null) {
                    sendResponse(exchange, 201, objectMapper.writeValueAsString(createdIncident));
                } else {
                    sendResponse(exchange, 400, "{\"error\": \"Failed to create incident\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class IncidentByIdHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/incidents/\\d+")) {
                Long incidentId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                Incident incident = incidentDAO.getIncidentById(incidentId);
                if (incident != null) {
                    sendResponse(exchange, 200, objectMapper.writeValueAsString(incident));
                } else {
                    sendResponse(exchange, 404, "{\"error\": \"Incident not found\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class ResourcesHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<Resource> resources = resourceDAO.getAllResources();
                sendResponse(exchange, 200, objectMapper.writeValueAsString(resources));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class ResourceByIdHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/resources/\\d+")) {
                Long resourceId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                Resource resource = resourceDAO.getResourceById(resourceId);
                if (resource != null) {
                    sendResponse(exchange, 200, objectMapper.writeValueAsString(resource));
                } else {
                    sendResponse(exchange, 404, "{\"error\": \"Resource not found\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class AvailableResourcesHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<Resource> resources = resourceDAO.getAvailableResources();
                sendResponse(exchange, 200, objectMapper.writeValueAsString(resources));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class SheltersHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<Shelter> shelters = shelterDAO.getAllShelters();
                sendResponse(exchange, 200, objectMapper.writeValueAsString(shelters));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class ShelterByIdHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/shelters/\\d+")) {
                Long shelterId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                Shelter shelter = shelterDAO.getShelterById(shelterId);
                if (shelter != null) {
                    sendResponse(exchange, 200, objectMapper.writeValueAsString(shelter));
                } else {
                    sendResponse(exchange, 404, "{\"error\": \"Shelter not found\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class VictimsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<Victim> victims = victimDAO.getAllVictims();
                sendResponse(exchange, 200, objectMapper.writeValueAsString(victims));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class VictimByIdHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/victims/\\d+")) {
                Long victimId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                Victim victim = victimDAO.getVictimById(victimId);
                if (victim != null) {
                    sendResponse(exchange, 200, objectMapper.writeValueAsString(victim));
                } else {
                    sendResponse(exchange, 404, "{\"error\": \"Victim not found\"}");
                }
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class IncidentsByUserHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/incidents/user/\\d+")) {
                Long userId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                List<Incident> incidents = incidentDAO.getIncidentsByUserId(userId);
                sendResponse(exchange, 200, objectMapper.writeValueAsString(incidents));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class IncidentsByStatusHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/incidents/status/[^/]+")) {
                String status = path.substring(path.lastIndexOf('/') + 1);
                List<Incident> incidents = incidentDAO.getIncidentsByStatus(status);
                sendResponse(exchange, 200, objectMapper.writeValueAsString(incidents));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class VictimsByIncidentHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/victims/incident/\\d+")) {
                Long incidentId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                List<Victim> victims = victimDAO.getVictimsByIncidentId(incidentId);
                sendResponse(exchange, 200, objectMapper.writeValueAsString(victims));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private class VictimsByShelterHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            if ("GET".equals(exchange.getRequestMethod()) && path.matches("/api/victims/shelter/\\d+")) {
                Long shelterId = Long.parseLong(path.substring(path.lastIndexOf('/') + 1));
                List<Victim> victims = victimDAO.getVictimsByShelterId(shelterId);
                sendResponse(exchange, 200, objectMapper.writeValueAsString(victims));
            } else {
                sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
            }
        }
    }
    
    private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(statusCode, response.length());
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes(StandardCharsets.UTF_8));
        }
    }
}
