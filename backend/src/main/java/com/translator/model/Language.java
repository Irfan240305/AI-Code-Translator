package com.translator.model;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public enum Language {
    JAVA("Java"),
    PYTHON("Python"),
    JAVASCRIPT("JavaScript"),
    TYPESCRIPT("TypeScript"),
    CPP("C++"),
    CSHARP("C#"),
    GO("Go"),
    RUST("Rust"),
    RUBY("Ruby"),
    PHP("PHP"),
    SWIFT("Swift"),
    KOTLIN("Kotlin");
    
    private final String displayName;
    
    Language(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public static List<String> getAllLanguages() {
        return Arrays.stream(values())
                .map(Language::getDisplayName)
                .collect(Collectors.toList());
    }
}
