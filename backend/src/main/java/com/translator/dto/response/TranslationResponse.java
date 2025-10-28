package com.translator.dto.response;

public class TranslationResponse {
    private boolean success;
    private String translatedCode;
    private String explanation;
    private String error;

    private TranslationResponse(boolean success, String translatedCode, String explanation, String error) {
        this.success = success;
        this.translatedCode = translatedCode;
        this.explanation = explanation;
        this.error = error;
    }

    public static TranslationResponse success(String translatedCode, String explanation) {
        return new TranslationResponse(true, translatedCode, explanation, null);
    }

    public static TranslationResponse error(String error) {
        return new TranslationResponse(false, null, null, error);
    }

    public boolean isSuccess() {
        return success;
    }

    public String getTranslatedCode() {
        return translatedCode;
    }

    public String getExplanation() {
        return explanation;
    }

    public String getError() {
        return error;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public void setTranslatedCode(String translatedCode) {
        this.translatedCode = translatedCode;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public void setError(String error) {
        this.error = error;
    }
}
