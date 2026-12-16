package com.ecart.client;

import com.ecart.exception.PriceApiException;
import com.ecart.exception.PriceNotFoundException;
import com.ecart.model.Product;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class EEPriceClient implements PriceClient {
    private static final URI BASE_URI = URI.create("https://equalexperts.github.io/");
    private final HttpClient httpClient;
    private final ObjectMapper objectMapper;
    private final URI baseUri;

    public EEPriceClient() {
        this.httpClient = HttpClient.newBuilder().build();
        this.objectMapper = new ObjectMapper();
        this.baseUri = BASE_URI;
    }

    @Override
    public BigDecimal getPrice(String productName) {
        HttpRequest request = HttpRequest.newBuilder().uri(baseUri.resolve(
                "backend-take-home-test-data/" + productName + ".json")).GET().build();

        HttpResponse<String> response;

        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            if(response.statusCode()==404){
                throw new PriceNotFoundException("Price not found for "+ productName);
            }

            if(response.statusCode()!=200){
                throw new PriceApiException("Failed to fetch price for " + productName +
                        ": HTTP " + response.statusCode());
            }

            Product product =  objectMapper.readValue(response.body(), Product.class);

            return product.price();
        }
        catch (JacksonException jacksonException){
            throw new PriceApiException("Failed to parse JSON response for " + productName,
                    jacksonException);
        }
        catch (IOException | InterruptedException exception){
            throw new PriceApiException("Network error", exception);
        }
    }
}
