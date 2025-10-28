package com.translator.client.impl;

import com.translator.client.GeminiClient;
import com.translator.model.gemini.GeminiRequest;
import com.translator.model.gemini.GeminiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class GeminiClientImpl implements GeminiClient {
    
    private final WebClient webClient;
    
    @Value("${gemini.api.key}")
    private String apiKey;
    
    @Value("${gemini.api.url}")
    private String apiUrl;
    
    public GeminiClientImpl(WebClient webClient) {
        this.webClient = webClient;
    }
    
    @Override
    public GeminiResponse generateContent(GeminiRequest request) {
        return webClient.post()
                .uri(apiUrl + "?key=" + apiKey)
                .header("Content-Type", "application/json")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GeminiResponse.class)
                .block();
    }
}
