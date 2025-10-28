package com.translator.service.impl;

import com.translator.dto.request.TranslationRequest;
import com.translator.dto.response.TranslationResponse;
import com.translator.model.gemini.GeminiRequest;
import com.translator.model.gemini.GeminiResponse;
import com.translator.service.TranslationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;

@Service
public class GeminiTranslationServiceImpl implements TranslationService {

    private final WebClient webClient;

    @Value("${gemini.api.key}")
    private String apiKey;

    @Value("${gemini.api.url}")
    private String apiUrl;

    public GeminiTranslationServiceImpl(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder
                .codecs(configurer -> configurer.defaultCodecs().maxInMemorySize(16 * 1024 * 1024))
                .build();
    }

    @Override
    public TranslationResponse translateCode(TranslationRequest request) {
        try {
            // Validate input
            if (request.getCode() == null || request.getCode().trim().isEmpty()) {
                return TranslationResponse.error("Code cannot be empty");
            }
            
            if (request.getSourceLanguage() == null || request.getTargetLanguage() == null) {
                return TranslationResponse.error("Source and target languages must be specified");
            }

            System.out.println("Starting translation from " + request.getSourceLanguage() + 
                             " to " + request.getTargetLanguage());

            String prompt = buildPrompt(request);
            GeminiRequest geminiRequest = createGeminiRequest(prompt);
            
            System.out.println("Calling Gemini API...");
            GeminiResponse geminiResponse = callGeminiAPI(geminiRequest);

            if (geminiResponse == null) {
                return TranslationResponse.error("No response from Gemini API");
            }

            if (geminiResponse.getCandidates() == null || geminiResponse.getCandidates().isEmpty()) {
                return TranslationResponse.error("No translation candidates returned");
            }

            String aiOutput = geminiResponse.getCandidates().get(0)
                    .getContent().getParts().get(0).getText();

            System.out.println("AI Response received: " + aiOutput.substring(0, Math.min(100, aiOutput.length())));

            String[] parts = aiOutput.split("\\|\\|\\|");
            String translatedCode = cleanCode(parts[0]);
            String explanation = parts.length > 1 ? cleanCode(parts[1]) : "Translation completed successfully";

            return TranslationResponse.success(translatedCode, explanation);

        } catch (WebClientResponseException e) {
            String errorMsg = "Gemini API Error [" + e.getStatusCode() + "]: " + e.getResponseBodyAsString();
            System.err.println(errorMsg);
            return TranslationResponse.error("Translation failed. Please check your API key and model access.");
        } catch (Exception e) {
            System.err.println("Translation error: " + e.getMessage());
            e.printStackTrace();
            return TranslationResponse.error("Translation failed: " + e.getMessage());
        }
    }

    private String buildPrompt(TranslationRequest request) {
        return String.format(
            "You are an expert code translator. Translate the following %s code to %s.\n\n" +
            "Source Code:\n%s\n\n" +
            "Requirements:\n" +
            "1. Provide clean, idiomatic %s code that maintains the same functionality\n" +
            "2. Follow %s best practices and conventions\n" +
            "3. Preserve the logic and behavior of the original code\n" +
            "4. Make the code production-ready\n\n" +
            "FORMAT YOUR RESPONSE EXACTLY AS:\n" +
            "CODE|||EXPLANATION\n\n" +
            "Where:\n" +
            "- CODE is the complete translated code (without markdown code blocks)\n" +
            "- ||| is the separator (use exactly three pipe characters)\n" +
            "- EXPLANATION is a brief 2-3 sentence explanation of the translation",
            request.getSourceLanguage(),
            request.getTargetLanguage(),
            request.getCode(),
            request.getTargetLanguage(),
            request.getTargetLanguage()
        );
    }

    private GeminiRequest createGeminiRequest(String prompt) {
        GeminiRequest.Part part = new GeminiRequest.Part(prompt);
        GeminiRequest.Content content = new GeminiRequest.Content(List.of(part));
        GeminiRequest.GenerationConfig config = new GeminiRequest.GenerationConfig(0.7, 8192);
        return new GeminiRequest(List.of(content), config);
    }

    private GeminiResponse callGeminiAPI(GeminiRequest request) {
        try {
            return webClient.post()
                    .uri(apiUrl + "?key=" + apiKey)
                    .header("Content-Type", "application/json")
                    .bodyValue(request)
                    .retrieve()
                    .bodyToMono(GeminiResponse.class)
                    .timeout(Duration.ofSeconds(30))
                    .onErrorResume(WebClientResponseException.class, e -> {
                        System.err.println("API Response Error: " + e.getResponseBodyAsString());
                        return Mono.error(e);
                    })
                    .block();
        } catch (Exception e) {
            System.err.println("Error calling Gemini API: " + e.getMessage());
            throw e;
        }
    }

    private String cleanCode(String code) {
        if (code == null) return "";
        // Remove markdown code blocks
        code = code.replaceAll("```[a-zA-Z]*\n?", ""); // Remove opening ```lang
        code = code.replaceAll("```", "");
        code = code.trim();
        return code;
    }
}
