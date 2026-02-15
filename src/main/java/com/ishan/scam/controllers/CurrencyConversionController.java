package com.ishan.scam.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ishan.scam.dto.ConversionResponseDto;
import com.ishan.scam.services.CurrencyConversionService;

@RestController
@CrossOrigin
@RequestMapping("/api/currency")
public class CurrencyConversionController {

    @Autowired
    private CurrencyConversionService currencyService;

    @GetMapping("/convert")
    public ResponseEntity<ConversionResponseDto> convert(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam Double amount) {
    	
//    	System.out.print(from + " " + to + " " + amount + " ");

        ConversionResponseDto response = currencyService.convert(from, to, amount);
        return ResponseEntity.ok(response);
    }
}
