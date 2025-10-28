package com.translator.client;

import com.translator.model.gemini.GeminiRequest;
import com.translator.model.gemini.GeminiResponse;

public interface GeminiClient {
    GeminiResponse generateContent(GeminiRequest request);
}
