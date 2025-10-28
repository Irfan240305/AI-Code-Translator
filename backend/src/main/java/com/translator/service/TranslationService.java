package com.translator.service;

import com.translator.dto.request.TranslationRequest;
import com.translator.dto.response.TranslationResponse;

public interface TranslationService {
    TranslationResponse translateCode(TranslationRequest request);
}
