package com.translator.util;

import org.springframework.stereotype.Component;

@Component
public class CodeCleaner {
    
    public String clean(String code) {
        if (code == null) {
            return "";
        }
        
        // Remove markdown code blocks
        code = code.replaceAll("```[a-zA-Z]*\\n?", "");

        code = code.replaceAll("```", "");
        
        // Trim whitespace
        code = code.trim();
        
        return code;
    }
}
