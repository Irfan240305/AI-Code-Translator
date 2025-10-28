package com.translator.dto.request;

public class TranslationRequest {
    private String code;
    private String sourceLanguage;
    private String targetLanguage;

    public TranslationRequest() {}

    public TranslationRequest(String code, String sourceLanguage, String targetLanguage) {
        this.code = code;
        this.sourceLanguage = sourceLanguage;
        this.targetLanguage = targetLanguage;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSourceLanguage() {
        return sourceLanguage;
    }

    public void setSourceLanguage(String sourceLanguage) {
        this.sourceLanguage = sourceLanguage;
    }

    public String getTargetLanguage() {
        return targetLanguage;
    }

    public void setTargetLanguage(String targetLanguage) {
        this.targetLanguage = targetLanguage;
    }
}
