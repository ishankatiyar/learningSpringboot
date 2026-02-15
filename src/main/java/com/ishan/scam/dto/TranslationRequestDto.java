package com.ishan.scam.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TranslationRequestDto {

    private String text;
    private String sourceLanguage;
    private String targetLanguage;

    // getters & setters
}
