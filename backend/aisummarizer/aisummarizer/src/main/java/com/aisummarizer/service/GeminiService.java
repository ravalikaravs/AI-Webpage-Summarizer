package com.aisummarizer.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    private final RestClient client;

    @Value("${gemini.api.url}")
    private String apiUrl;

    @Value("${gemini.model}")
    private String model;

    @Value("${gemini.api.key}")
    private String apiKey;

    public GeminiService(RestClient client){
        this.client = client;
    }

    public String summarize(String webpageText) {

        String prompt = """
            Summarize the following webpage content.
            Identify the main topic and important points.
            Keep the summary clear and concise.

            Webpage content:
            """ + webpageText;

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of(
                                "parts", List.of(
                                        Map.of("text", prompt)
                                )
                        )
                )
        );
        String endpoint = apiUrl + model + ":generateContent";

        JsonNode response = client.post()
                .uri(endpoint)
                .header("x-goog-api-key", apiKey)
                .body(requestBody)
                .retrieve()
                .body(JsonNode.class);

        return response
                .path("candidates")
                .path(0)
                .path("content")
                .path("parts")
                .path(0)
                .path("text")
                .asText();
    }
}
