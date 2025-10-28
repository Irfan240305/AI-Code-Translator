package com.translator.service;

import com.translator.dto.request.TranslationRequest;
import com.translator.dto.response.TranslationResponse;
import com.translator.service.impl.GeminiTranslationServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.reactive.function.client.WebClient;

import static org.junit.jupiter.api.Assertions.*;

public class TranslationServiceTest {

    @Mock
    private WebClient webClient;

    @InjectMocks
    private GeminiTranslationServiceImpl translationService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testTranslationRequestCreation() {
        TranslationRequest request = new TranslationRequest();
        request.setCode("public class Hello {}");
        request.setSourceLanguage("Java");
        request.setTargetLanguage("Python");

        assertNotNull(request);
        assertEquals("Java", request.getSourceLanguage());
        assertEquals("Python", request.getTargetLanguage());
        assertEquals("public class Hello {}", request.getCode());
    }

    @Test
    public void testTranslationResponseCreation() {
        TranslationResponse response = TranslationResponse.success("print('hello')", "Converted Java to Python");
        
        assertNotNull(response);
        assertTrue(response.isSuccess());
        assertEquals("print('hello')", response.getTranslatedCode());
        assertEquals("Converted Java to Python", response.getExplanation());
    }

    @Test
    public void testTranslationErrorResponse() {
        TranslationResponse response = TranslationResponse.error("API Error");
        
        assertNotNull(response);
        assertFalse(response.isSuccess());
        assertEquals("API Error", response.getError());
    }
}
