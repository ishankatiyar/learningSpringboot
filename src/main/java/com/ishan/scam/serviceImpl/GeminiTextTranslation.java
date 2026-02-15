//package com.ishan.scam.serviceImpl;
//
//import org.springframework.stereotype.Service;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import com.fasterxml.jackson.databind.JsonNode;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.google.api.client.util.Value;
//
//@Service
//public class GeminiTextTranslation {
//
//    @Value("${gemini.api.key}")
//    private String apiKey;
//
//    private final WebClient webClient = WebClient.builder()
//            .baseUrl("https://generativelanguage.googleapis.com")
//            .build();
//
//    public String translateText(String text, String sourceLang, String targetLang) {
//
//        String prompt = """
//                Translate the following text from %s to %s.
//                Only return the translated text.
//                
//                Text:
//                %s
//                """.formatted(sourceLang, targetLang, text);
//
//        String requestBody = """
//        {
//          "contents": [{
//            "parts": [{
//              "text": "%s"
//            }]
//          }]
//        }
//        """.formatted(prompt);
//
//        String response = webClient.post()
//                .uri("/v1beta/models/gemini-pro:generateContent?key=" + apiKey)
//                .header("Content-Type", "application/json")
//                .bodyValue(requestBody)
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();
//
//        return extractText(response);
//    }
//
//    private String extractText(String json) {
//        try {
//            ObjectMapper mapper = new ObjectMapper();
//            JsonNode root = mapper.readTree(json);
//
//            return root
//                    .path("candidates")
//                    .get(0)
//                    .path("content")
//                    .path("parts")
//                    .get(0)
//                    .path("text")
//                    .asText();
//
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to parse Gemini response");
//        }
//    }
//}




package com.ishan.scam.serviceImpl;

import org.springframework.stereotype.Component;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

@Component
public class GeminiTextTranslation {

    public String translateText(String text, String sourceLang, String targetLang) {

        // Make sure you set environment variable:
        // GEMINI_API_KEY=your_real_key_here

        Client client = Client.builder().apiKey("AIzaSyDc8Vt6ujhVMel48FCRHxuVbT9dfGZ3Utw").build();

        String prompt = """
                Translate the following text from %s to %s.
                Only return the translated text.
                
                Text:
                %s
                """.formatted(sourceLang, targetLang, text);

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",   
                        prompt,
                        null
                );
        

        String category = response.text().trim().toUpperCase();
        System.out.print(category);

        return category;
    }
}

