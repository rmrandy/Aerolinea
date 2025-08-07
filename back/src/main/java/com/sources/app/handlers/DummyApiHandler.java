package com.sources.app.handlers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sources.app.util.HibernateUtil;

import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/**
 * Handler para APIs dummy que no dependen de la base de datos
 */
public class DummyApiHandler {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Handler para el endpoint de prueba de conexión
     */
    public static class TestConnectionHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("message", "¡Conexión exitosa entre frontend y backend!");
            response.put("timestamp", System.currentTimeMillis());
            response.put("server", "Backend Aerolínea");
            response.put("version", "1.0.0");

            String jsonResponse = objectMapper.writeValueAsString(response);
            
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }
        }
    }

    /**
     * Handler para obtener datos dummy de vuelos
     */
    public static class DummyFlightsHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            Map<String, Object>[] flights = new Map[3];
            
            // Vuelo 1
            Map<String, Object> flight1 = new HashMap<>();
            flight1.put("id", 1);
            flight1.put("origen", "México");
            flight1.put("destino", "Madrid");
            flight1.put("fecha", "2024-01-15");
            flight1.put("precio", 850.00);
            flight1.put("aerolinea", "Aeroméxico");
            flights[0] = flight1;

            // Vuelo 2
            Map<String, Object> flight2 = new HashMap<>();
            flight2.put("id", 2);
            flight2.put("origen", "Madrid");
            flight2.put("destino", "París");
            flight2.put("fecha", "2024-01-20");
            flight2.put("precio", 320.00);
            flight2.put("aerolinea", "Iberia");
            flights[1] = flight2;

            // Vuelo 3
            Map<String, Object> flight3 = new HashMap<>();
            flight3.put("id", 3);
            flight3.put("origen", "París");
            flight3.put("destino", "Roma");
            flight3.put("fecha", "2024-01-25");
            flight3.put("precio", 280.00);
            flight3.put("aerolinea", "Air France");
            flights[2] = flight3;

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("data", flights);
            response.put("total", flights.length);

            String jsonResponse = objectMapper.writeValueAsString(response);
            
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }
        }
    }

    /**
     * Handler para obtener datos dummy de usuarios
     */
    public static class DummyUsersHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            Map<String, Object>[] users = new Map[2];
            
            // Usuario 1
            Map<String, Object> user1 = new HashMap<>();
            user1.put("id", 1);
            user1.put("nombre", "Juan Pérez");
            user1.put("email", "juan.perez@email.com");
            user1.put("telefono", "+52 55 1234 5678");
            user1.put("pais", "México");
            users[0] = user1;

            // Usuario 2
            Map<String, Object> user2 = new HashMap<>();
            user2.put("id", 2);
            user2.put("nombre", "María García");
            user2.put("email", "maria.garcia@email.com");
            user2.put("telefono", "+34 91 8765 4321");
            user2.put("pais", "España");
            users[1] = user2;

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("data", users);
            response.put("total", users.length);

            String jsonResponse = objectMapper.writeValueAsString(response);
            
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);
            
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(jsonResponse.getBytes());
            }
        }
    }
}
