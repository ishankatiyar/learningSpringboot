package com.ishan.scam.dto;

public class TranslationResponseDto {

    private String translatedText;

    public TranslationResponseDto(String translatedText) {
        this.translatedText = translatedText;
    }

    public String getTranslatedText() {
        return translatedText;
    }
}
