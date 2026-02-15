package com.ishan.scam.serviceImpl;

import org.springframework.stereotype.Component;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Component
public class GeminiClient {

    public String classifyScam(String description) {

        // Make sure you set environment variable:
        // GEMINI_API_KEY=your_real_key_here

        Client client = Client.builder().apiKey("AIzaSyBG1V-_o638HLirjWSKa65xtQlV-VFtYUM").build();

        String prompt = """
                Categorize the following scam description into one of these categories:

                PICKPOCKET
                FAKE_GUIDE
                TAXI_FRAUD
                CARD_SKIMMING
                OVERCHARGING

                Respond ONLY with the exact category name.

                Description:
                """ + description;

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",   
                        prompt,
                        null
                );

        String category = response.text().trim().toUpperCase();

        return category;
    }
}

