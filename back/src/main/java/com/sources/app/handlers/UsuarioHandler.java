package com.sources.app.handlers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sources.app.dao.UsuarioDAO;
import com.sources.app.entities.Usuario;
import com.sources.app.util.HibernateUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Handler para las APIs de gestión de usuarios
 */
public class UsuarioHandler {

    private static final ObjectMapper objectMapper = new ObjectMapper();
    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /**
     * Handler para registro de usuarios
     */
    public static class RegistroHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"POST".equals(exchange.getRequestMethod())) {
                sendErrorResponse(exchange, 405, "Método no permitido");
                return;
            }

            try {
                // Leer el cuerpo de la petición
                InputStream requestBody = exchange.getRequestBody();
                Map<String, Object> requestData = objectMapper.readValue(requestBody, Map.class);

                // Validar campos requeridos
                String email = (String) requestData.get("email");
                String password = (String) requestData.get("password");
                String nombres = (String) requestData.get("nombres");
                String apellidos = (String) requestData.get("apellidos");
                Integer edad = (Integer) requestData.get("edad");
                String paisOrigen = (String) requestData.get("paisOrigen");
                String numeroPasaporte = (String) requestData.get("numeroPasaporte");
                String captcha = (String) requestData.get("captcha");

                // Validaciones básicas
                if (email == null || password == null || nombres == null || apellidos == null) {
                    sendErrorResponse(exchange, 400, "Campos requeridos faltantes");
                    return;
                }

                // Validar captcha (simulado)
                if (!"1234".equals(captcha)) {
                    sendErrorResponse(exchange, 400, "Captcha incorrecto");
                    return;
                }

                // Verificar si el email ya existe
                if (usuarioDAO.existeEmail(email)) {
                    sendErrorResponse(exchange, 409, "El email ya está registrado");
                    return;
                }

                // Verificar si el pasaporte ya existe
                if (numeroPasaporte != null && usuarioDAO.existePasaporte(numeroPasaporte)) {
                    sendErrorResponse(exchange, 409, "El número de pasaporte ya está registrado");
                    return;
                }

                // Crear el usuario
                Usuario usuario = new Usuario();
                usuario.setEmail(email);
                usuario.setPassword(password); // En producción, esto debería estar hasheado
                usuario.setNombres(nombres);
                usuario.setApellidos(apellidos);
                usuario.setEdad(edad);
                usuario.setPaisOrigen(paisOrigen);
                usuario.setNumeroPasaporte(numeroPasaporte);
                usuario.setTipoUsuario(Usuario.TipoUsuario.VISITANTE_REGISTRADO);
                usuario.setTokenVerificacion(UUID.randomUUID().toString());

                // Guardar el usuario
                Usuario usuarioGuardado = usuarioDAO.guardar(usuario);

                // Preparar respuesta
                Map<String, Object> response = new HashMap<>();
                response.put("status", "success");
                response.put("message", "Usuario registrado exitosamente");
                response.put("data", Map.of(
                    "id", usuarioGuardado.getId(),
                    "email", usuarioGuardado.getEmail(),
                    "nombres", usuarioGuardado.getNombres(),
                    "apellidos", usuarioGuardado.getApellidos(),
                    "tipoUsuario", usuarioGuardado.getTipoUsuario().name()
                ));

                sendJsonResponse(exchange, 201, response);

            } catch (Exception e) {
                sendErrorResponse(exchange, 500, "Error interno del servidor: " + e.getMessage());
            }
        }
    }

    /**
     * Handler para login de usuarios
     */
    public static class LoginHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"POST".equals(exchange.getRequestMethod())) {
                sendErrorResponse(exchange, 405, "Método no permitido");
                return;
            }

            try {
                // Leer el cuerpo de la petición
                InputStream requestBody = exchange.getRequestBody();
                Map<String, Object> requestData = objectMapper.readValue(requestBody, Map.class);

                String email = (String) requestData.get("email");
                String password = (String) requestData.get("password");

                if (email == null || password == null) {
                    sendErrorResponse(exchange, 400, "Email y password son requeridos");
                    return;
                }

                // Buscar usuario
                var usuarioOpt = usuarioDAO.buscarPorEmailYPassword(email, password);
                
                if (usuarioOpt.isEmpty()) {
                    sendErrorResponse(exchange, 401, "Credenciales inválidas");
                    return;
                }

                Usuario usuario = usuarioOpt.get();
                
                // Actualizar último acceso
                usuarioDAO.actualizarUltimoAcceso(usuario.getId());

                // Preparar respuesta
                Map<String, Object> response = new HashMap<>();
                response.put("status", "success");
                response.put("message", "Login exitoso");
                response.put("data", Map.of(
                    "id", usuario.getId(),
                    "email", usuario.getEmail(),
                    "nombres", usuario.getNombres(),
                    "apellidos", usuario.getApellidos(),
                    "tipoUsuario", usuario.getTipoUsuario().name(),
                    "puedeHacerReservaciones", usuario.puedeHacerReservaciones(),
                    "puedeDejarComentarios", usuario.puedeDejarComentarios(),
                    "emailVerificado", usuario.getEmailVerificado()
                ));

                sendJsonResponse(exchange, 200, response);

            } catch (Exception e) {
                sendErrorResponse(exchange, 500, "Error interno del servidor: " + e.getMessage());
            }
        }
    }

    /**
     * Handler para obtener todos los usuarios (solo administradores)
     */
    public static class ListarUsuariosHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"GET".equals(exchange.getRequestMethod())) {
                sendErrorResponse(exchange, 405, "Método no permitido");
                return;
            }

            try {
                List<Usuario> usuarios = usuarioDAO.obtenerTodos();
                
                Map<String, Object> response = new HashMap<>();
                response.put("status", "success");
                response.put("data", usuarios.stream().map(this::convertirUsuarioAMap).toList());
                response.put("total", usuarios.size());

                sendJsonResponse(exchange, 200, response);

            } catch (Exception e) {
                sendErrorResponse(exchange, 500, "Error interno del servidor: " + e.getMessage());
            }
        }

        private Map<String, Object> convertirUsuarioAMap(Usuario usuario) {
            Map<String, Object> map = new HashMap<>();
            map.put("id", usuario.getId());
            map.put("email", usuario.getEmail());
            map.put("nombres", usuario.getNombres());
            map.put("apellidos", usuario.getApellidos());
            map.put("edad", usuario.getEdad());
            map.put("paisOrigen", usuario.getPaisOrigen());
            map.put("numeroPasaporte", usuario.getNumeroPasaporte());
            map.put("tipoUsuario", usuario.getTipoUsuario().name());
            map.put("activo", usuario.getActivo());
            map.put("fechaRegistro", usuario.getFechaRegistro());
            map.put("ultimoAcceso", usuario.getUltimoAcceso());
            map.put("emailVerificado", usuario.getEmailVerificado());
            return map;
        }
    }

    /**
     * Handler para obtener estadísticas de usuarios
     */
    public static class EstadisticasHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"GET".equals(exchange.getRequestMethod())) {
                sendErrorResponse(exchange, 405, "Método no permitido");
                return;
            }

            try {
                Map<String, Object> estadisticas = new HashMap<>();
                estadisticas.put("totalUsuarios", usuarioDAO.contarActivos());
                estadisticas.put("administradores", usuarioDAO.contarPorTipo(Usuario.TipoUsuario.ADMINISTRADOR));
                estadisticas.put("empleados", usuarioDAO.contarPorTipo(Usuario.TipoUsuario.EMPLEADO));
                estadisticas.put("visitantesRegistrados", usuarioDAO.contarPorTipo(Usuario.TipoUsuario.VISITANTE_REGISTRADO));
                estadisticas.put("webservices", usuarioDAO.contarPorTipo(Usuario.TipoUsuario.WEBSERVICE));

                Map<String, Object> response = new HashMap<>();
                response.put("status", "success");
                response.put("data", estadisticas);

                sendJsonResponse(exchange, 200, response);

            } catch (Exception e) {
                sendErrorResponse(exchange, 500, "Error interno del servidor: " + e.getMessage());
            }
        }
    }

    /**
     * Handler para verificar email
     */
    public static class VerificarEmailHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            HibernateUtil.setCorsHeaders(exchange);
            
            if ("OPTIONS".equals(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(200, -1);
                return;
            }

            if (!"POST".equals(exchange.getRequestMethod())) {
                sendErrorResponse(exchange, 405, "Método no permitido");
                return;
            }

            try {
                // Obtener token de la URL
                String query = exchange.getRequestURI().getQuery();
                String token = null;
                
                if (query != null && query.contains("token=")) {
                    token = query.split("token=")[1];
                }

                if (token == null) {
                    sendErrorResponse(exchange, 400, "Token de verificación requerido");
                    return;
                }

                // Buscar usuario por token
                var usuarioOpt = usuarioDAO.buscarPorTokenVerificacion(token);
                
                if (usuarioOpt.isEmpty()) {
                    sendErrorResponse(exchange, 404, "Token de verificación inválido");
                    return;
                }

                Usuario usuario = usuarioOpt.get();
                
                // Verificar email
                usuarioDAO.verificarEmail(usuario.getId());

                Map<String, Object> response = new HashMap<>();
                response.put("status", "success");
                response.put("message", "Email verificado exitosamente");

                sendJsonResponse(exchange, 200, response);

            } catch (Exception e) {
                sendErrorResponse(exchange, 500, "Error interno del servidor: " + e.getMessage());
            }
        }
    }

    // Métodos de utilidad
    private static void sendJsonResponse(HttpExchange exchange, int statusCode, Object data) throws IOException {
        String jsonResponse = objectMapper.writeValueAsString(data);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(statusCode, jsonResponse.getBytes().length);
        
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(jsonResponse.getBytes());
        }
    }

    private static void sendErrorResponse(HttpExchange exchange, int statusCode, String message) throws IOException {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("status", "error");
        errorResponse.put("message", message);
        
        sendJsonResponse(exchange, statusCode, errorResponse);
    }
}
