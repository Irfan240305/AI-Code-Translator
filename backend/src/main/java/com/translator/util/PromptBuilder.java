package com.translator.util;

import com.translator.dto.request.TranslationRequest;
import org.springframework.stereotype.Component;

@Component
public class PromptBuilder {
    
    public String buildPrompt(TranslationRequest request) {
        StringBuilder prompt = new StringBuilder();
        
        prompt.append("Translate this ")
              .append(request.getSourceLanguage())
              .append(" code to ")
              .append(request.getTargetLanguage())
              .append(":\n\n");
        
        prompt.append(request.getCode()).append("\n\n");
        
        prompt.append("Format: CODE|||EXPLANATION");
        
        return prompt.toString();
    }
}
