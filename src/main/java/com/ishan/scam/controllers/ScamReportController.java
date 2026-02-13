package com.ishan.scam.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ishan.scam.dto.CreateScamRequestDto;
import com.ishan.scam.dto.ScamResponseDto;
import com.ishan.scam.dto.ScamStatsDto;
import com.ishan.scam.entities.ScamType;
import com.ishan.scam.services.ScamReportService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/scams")
@CrossOrigin
public class ScamReportController {

    private final ScamReportService service;

    public ScamReportController(ScamReportService service) {
        this.service = service;
    }
    
    @GetMapping("/test")
    public String test() {
        return "Working!";
    }



    @PostMapping
    public ResponseEntity<ScamResponseDto> createScam(
            @Valid @RequestBody CreateScamRequestDto request) {

        ScamResponseDto response = service.createScam(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    
    @GetMapping
    public ResponseEntity<List<ScamResponseDto>> getAllScams(
            @RequestParam(required = false) ScamType type) {

//        if (type != null) {
//            return ResponseEntity.ok(service.getByType(type));
//        }

        return ResponseEntity.ok(service.getAllScams());
    }
    
    @GetMapping("/stats")
    public ResponseEntity<List<ScamStatsDto>> getScamStats() {
        return ResponseEntity.ok(service.getScamStatsDescending());
    }

}
