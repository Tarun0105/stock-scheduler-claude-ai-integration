package com.example.stockMarketEmailScheduler.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Service
public class ClaudeService {

    private final WebClient webClient;

    @Value("${claude.api.url}")
    private String apiUrl;

    @Value("${claude.api.key}")
    private String apiKey;

    public ClaudeService(WebClient webClient) {
        this.webClient = webClient;
    }

    public String getStockRecommendation() {

        String prompt = "Give 4 stocks for 3-5 day swing trade in India";

        Map<String, Object> requestBody = Map.of(
                "model", "claude-3-haiku-20240307",
                "max_tokens", 200,
                "messages", new Object[]{
                        Map.of(
                                "role", "user",
                                "content", new Object[]{
                                        Map.of(
                                                "type", "text",
                                                "text", prompt
                                        )
                                }
                        )
                }
        );

        return webClient.post()
                .uri("https://api.anthropic.com/v1/messages")
                .header("x-api-key", apiKey.trim())   // IMPORTANT
                .header("anthropic-version", "2023-06-01")
                .header("content-type", "application/json")
                .bodyValue(requestBody)
                .retrieve()
                .onStatus(
                        status -> status.isError(),
                        response -> response.bodyToMono(String.class)
                                .map(error -> new RuntimeException("Claude Error: " + error))
                )
                .bodyToMono(String.class)
                .block();
    }
}