package com.ecart.client;

import com.ecart.exception.PriceApiException;
import com.ecart.exception.PriceNotFoundException;
import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;

class EEPriceClientTest {
    private HttpServer server;
    private String baseUrl;

    private void startServer(int status, String body) throws IOException {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/backend-take-home-test-data/", exchange -> {
            byte[] response = body.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, response.length);
            exchange.getResponseBody().write(response);
            exchange.close();
        });
        server.start();
        baseUrl = "http://127.0.0.1:" + server.getAddress().getPort() + "/";
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void shouldReturnPriceForProduct() throws IOException {
        startServer(200, "{\"title\":\"cornflakes\",\"price\":2.50}");

        assertEquals("2.50", pricingClient().getPrice("cornflakes").toString());
    }

    @Test
    void shouldThrowExceptionForMissingPrice() throws IOException {
        startServer(404, "");

        PriceNotFoundException exception = assertThrows(PriceNotFoundException.class,
                () -> pricingClient().getPrice("new-product"));
        assertEquals("Price not found for new-product", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForUnexpectedStatus() throws IOException {
        startServer(503, "");

        PriceApiException exception = assertThrows(PriceApiException.class,
                () -> pricingClient().getPrice("server-error"));
        assertEquals("Failed to fetch price for server-error: HTTP 503", exception.getMessage());
    }

    @Test
    void shouldThrowExceptionForMalformedJson() throws IOException {
        startServer(200, "{invalid");

        PriceApiException exception = assertThrows(PriceApiException.class,
                () -> pricingClient().getPrice("invalid-json"));
        assertEquals("Failed to parse JSON response for invalid-json", exception.getMessage());
        assertInstanceOf(com.fasterxml.jackson.core.JacksonException.class, exception.getCause());
    }

    @Test
    void shouldThrowExceptionForNullProductPrice() throws IOException {
        startServer(200, "{\"title\":\"missing price\",\"price\":null}");

        assertThrows(PriceApiException.class,
                () -> pricingClient().getPrice("null-price"));
    }

    @Test
    void shouldThrowExceptionForNegativeProductPrice() throws IOException {
        startServer(200, "{\"title\":\"negative price\",\"price\":-1}");

        assertThrows(PriceApiException.class,
                () -> pricingClient().getPrice("negative-price"));
    }

    @Test
    void shouldThrowExceptionForNetworkFailure() throws IOException {
        startServer(200, "{\"title\":\"cornflakes\",\"price\":2.50}");
        server.stop(0);
        server = null;

        PriceApiException exception = assertThrows(PriceApiException.class,
                () -> pricingClient().getPrice("cornflakes"));
        assertEquals("Network error", exception.getMessage());
        assertInstanceOf(IOException.class, exception.getCause());
    }

    private EEPriceClient pricingClient() {
        EEPriceClient client = new EEPriceClient();
        try {
            Field baseUri = EEPriceClient.class.getDeclaredField("baseUri");
            baseUri.setAccessible(true);
            baseUri.set(client, URI.create(baseUrl));
            return client;
        } catch (ReflectiveOperationException exception) {
            throw new AssertionError("Could not configure pricing client for test", exception);
        }
    }
}
