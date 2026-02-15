package com.ishan.scam.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ishan.scam.dto.ScamRequestAI;
import com.ishan.scam.dto.ScamResponseAI;
import com.ishan.scam.entities.ScamType;
import com.ishan.scam.services.ScamServiceAI;

@RestController
@CrossOrigin
@RequestMapping("/api/scams")
public class ScamControllerAI {

    private final ScamServiceAI scamServiceAI;

    public ScamControllerAI(ScamServiceAI scamServiceAI) {
        this.scamServiceAI = scamServiceAI;
    }

    @PostMapping("/classify")
    public ResponseEntity<ScamResponseAI> classifyScam(
            @RequestBody ScamRequestAI request) {

        ScamType category = scamServiceAI.classify(request.getDescription());
        return ResponseEntity.ok(new ScamResponseAI(category));
    }
}
