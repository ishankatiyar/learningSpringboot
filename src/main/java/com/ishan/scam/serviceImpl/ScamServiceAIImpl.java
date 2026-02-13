package com.ishan.scam.serviceImpl;

import org.springframework.stereotype.Service;

import com.ishan.scam.entities.ScamType;
import com.ishan.scam.services.ScamServiceAI;

@Service
public class ScamServiceAIImpl implements ScamServiceAI{
	

	 private final GeminiClient geminiClient;

	    public ScamServiceAIImpl(GeminiClient geminiClient) {
	        this.geminiClient = geminiClient;
	    }

	    @Override
	    public ScamType classify(String description) {

	        String aiResponse = geminiClient.classifyScam(description);

	        return ScamType.valueOf(aiResponse);
	    }
	

}
