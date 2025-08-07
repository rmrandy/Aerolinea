package com.sources.app.util;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Clase de utilidad para realizar peticiones HTTP.
 */
public class HttpClientUtil {
    private static final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    /**
     * Realiza una petición GET a la URL especificada.
     *
     * @param url La URL a la que hacer la petición
     * @return La respuesta como String
     * @throws IOException Si hay un error de I/O
     * @throws InterruptedException Si la petición es interrumpida
     */
    public static String get(String url) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    /**
     * Realiza una petición POST a la URL especificada con el cuerpo JSON.
     *
     * @param url La URL a la que hacer la petición
     * @param jsonBody El cuerpo JSON de la petición
     * @return La respuesta como String
     * @throws IOException Si hay un error de I/O
     * @throws InterruptedException Si la petición es interrumpida
     */
    public static String post(String url, String jsonBody) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .uri(URI.create(url))
                .header("Content-Type", "application/json")
                .timeout(Duration.ofSeconds(10))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }
}
