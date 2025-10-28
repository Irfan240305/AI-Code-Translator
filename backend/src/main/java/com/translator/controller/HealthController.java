// package com.translator.controller;

// import com.translator.dto.request.TranslationRequest;
// import com.translator.dto.response.TranslationResponse;
// import com.translator.service.TranslationService;
// import org.springframework.web.bind.annotation.*;

// import java.util.Arrays;
// import java.util.List;

// @RestController
// public class HealthController {
    
//     @GetMapping("/health")
//     public String health() {
//         return "AI Code Translator is running";
//     }
// }
// @RequestMapping("/api/translate")
// class TranslationController {
    
//     private final TranslationService translationService;
    
//     public TranslationController(TranslationService translationService) {
//         this.translationService = translationService;
//     }
    
//     @PostMapping
//     public TranslationResponse translateCode(@RequestBody TranslationRequest request) {
//         return translationService.translateCode(request);
//     }
    
//     @GetMapping("/languages")
//     public List<String> getSupportedLanguages() {
//         return Arrays.asList(
//             "Java", "Python", "JavaScript", "TypeScript", "C++", 
//             "C#", "Go", "Rust", "Ruby", "PHP", "Swift", "Kotlin"
//         );
//     }
    
//     @GetMapping("/health")
//     public String health() {
//         return "AI Code Translator is running";
//     }
// }
