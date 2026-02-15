package com.ishan.scam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishan.scam.dto.TranslationRequestDto;
import com.ishan.scam.dto.TranslationResponseDto;
import com.ishan.scam.serviceImpl.GeminiTextTranslation;

@RestController
@CrossOrigin
@RequestMapping("/api/translate")
public class TranslationController {

    @Autowired
    private GeminiTextTranslation geminiService;

    @PostMapping
    public ResponseEntity<TranslationResponseDto> translate(
            @RequestBody TranslationRequestDto request) {

        String result = geminiService.translateText(
                request.getText(),
                request.getSourceLanguage(),
                request.getTargetLanguage()
        );

        return ResponseEntity.ok(new TranslationResponseDto(result));
    }
}
