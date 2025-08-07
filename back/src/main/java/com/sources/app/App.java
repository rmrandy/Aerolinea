package com.sources.app;

import com.sources.app.util.HibernateUtil;
import com.sun.net.httpserver.HttpServer;
import org.hibernate.Session;
import java.net.InetAddress;
import java.net.*;
import java.util.Enumeration;
import java.net.InetSocketAddress;

/**
 * Clase principal de la aplicación para el backend de Aerolínea.
 * Inicializa la conexión a la base de datos y el servidor HTTP.
 */
public class App {

    /**
     * Constructor privado para prevenir la instanciación de la clase de utilidad.
     */
    private App() {
        // Prevent instantiation
    }

    private static String getLocalExternalIp() {
        try {
            Enumeration<NetworkInterface> interfaces = NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                NetworkInterface iface = interfaces.nextElement();
                // Ignora interfaces inactivas o de loopback
                if (!iface.isUp() || iface.isLoopback()) continue;
                Enumeration<InetAddress> addresses = iface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress addr = addresses.nextElement();
                    // Solo direcciones IPv4 que no sean loopback o de enlace local
                    if (addr instanceof Inet4Address && !addr.isLoopbackAddress() && !addr.isLinkLocalAddress()) {
                        return addr.getHostAddress();
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
        }
        return "127.0.0.1";
    }

    /**
     * El punto de entrada principal de la aplicación.
     * Inicializa el servidor, configura los manejadores de contexto para varios endpoints de la API,
     * realiza comprobaciones iniciales de la base de datos e inicia el servidor HTTP.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     * @throws Exception Si hay un error al iniciar el servidor o conectarse a la base de datos.
     */
    public static void main(String[] args) throws Exception {
        // Prueba de conexión a la base de datos
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            if (session.isConnected()) {
                System.out.println("Conexión exitosa a la base de datos!");
            } else {
                System.err.println("No se pudo establecer conexión a la base de datos.");
            }
        } catch (Exception e) {
            System.err.println("Error al conectar con la base de datos:");
            e.printStackTrace();
        }

        String ip = getLocalExternalIp();

        // Solicitar puerto por consola
        System.out.println("Ingrese el puerto para iniciar el servidor (predeterminado: 8080): ");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        String portInput = scanner.nextLine().trim();
        
        int port = portInput.isEmpty() ? 8080 : Integer.parseInt(portInput);

        // Crear el servidor HTTP
        HttpServer server = HttpServer.create(new InetSocketAddress(ip, port), 0);

        // Configurar endpoints básicos
        server.createContext("/", exchange -> {
            HibernateUtil.setCorsHeaders(exchange);
            String response = "Servidor de Aerolínea funcionando correctamente";
            exchange.sendResponseHeaders(200, response.getBytes().length);
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        server.createContext("/health", exchange -> {
            HibernateUtil.setCorsHeaders(exchange);
            String response = "{\"status\": \"OK\", \"message\": \"Servidor funcionando correctamente\"}";
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, response.getBytes().length);
            exchange.getResponseBody().write(response.getBytes());
            exchange.close();
        });

        // Configurar el executor
        server.setExecutor(null);

        // Iniciar el servidor
        server.start();
        System.out.println("Servidor iniciado en http://" + ip + ":" + port);
        System.out.println("Presiona Ctrl+C para detener el servidor");
    }
}
