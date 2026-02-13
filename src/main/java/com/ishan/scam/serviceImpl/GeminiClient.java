//package com.ishan.scam.serviceImpl;
//
//import java.util.Map;
//
//import org.springframework.stereotype.Component;
//import org.springframework.web.reactive.function.client.WebClient;
//
//@Component
//public class GeminiClient {
//
//    private final WebClient webClient;
//
////    @Value("${gemini.api.key}")
//    private String apiKey = "AIzaSyBG1V-_o638HLirjWSKa65xtQlV-VFtYUM";
//
//    public GeminiClient(WebClient.Builder builder) {
//        this.webClient = builder.baseUrl("https://generativelanguage.googleapis.com").build();
//    }
//
//    public String classifyScam(String description) {
//
//        String prompt = """
//                Categorize the following scam description into one of these categories:
//
//                PICKPOCKET
//                FAKE_GUIDE
//                TAXI_FRAUD
//                CARD_SKIMMING
//                OVERCHARGING
//
//                Respond ONLY with the exact category name.
//
//                Description:
//                """ + description;
//
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[]{
//                        Map.of(
//                                "parts", new Object[]{
//                                        Map.of("text", prompt)
//                                }
//                        )
//                }
//        );
//
//        String response = webClient.post()
//                .uri(uriBuilder ->
//                        uriBuilder
//                                .path("/v1beta/models/gemini-1.5-flash:generateContent")
//                                .queryParam("key", apiKey)
//                                .build()
//                )
//                .bodyValue(requestBody)
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();
//
//        // Extract category manually (quick parsing)
//        return extractCategory(response);
//    }
//
//    private String extractCategory(String response) {
//        if (response == null) return null;
//
//        // Simple extraction (since Gemini response is JSON)
//        int start = response.indexOf("\"text\":");
//        if (start == -1) return null;
//
//        String extracted = response.substring(start + 7);
//        extracted = extracted.split("\"")[1];
//
//        return extracted.trim().toUpperCase();
//    }
//}
//package com.ishan.scam.serviceImpl;
//
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//import org.springframework.web.reactive.function.client.WebClient;
//
//import reactor.core.publisher.Mono;
//
//@Component
//public class GeminiClient {
//
//    private final WebClient webClient;
//
//    @Value("${gemini.api.key}")
//    private String apiKey;
//
//    public GeminiClient(WebClient.Builder builder) {
//        this.webClient = builder
//                .baseUrl("https://generativelanguage.googleapis.com")
//                .build();
//    }
//
//    public String classifyScam(String description) {
//
//        String prompt = """
//                Categorize the following scam description into one of these categories:
//
//                PICKPOCKET
//                FAKE_GUIDE
//                TAXI_FRAUD
//                CARD_SKIMMING
//                OVERCHARGING
//
//                Respond ONLY with the exact category name.
//
//                Description:
//                """ + description;
//
//        Map<String, Object> requestBody = Map.of(
//                "contents", new Object[]{
//                        Map.of(
//                                "parts", new Object[]{
//                                        Map.of("text", prompt)
//                                }
//                        )
//                }
//        );
//
//        String response = webClient.post()
//                .uri(uriBuilder ->
//                        uriBuilder
//                        .path("/v1/models/gemini-1.5-flash:generateContent")
//                                .queryParam("key", apiKey)
//                                .build()
//                )
//                .bodyValue(requestBody)
//                .retrieve()
//                .onStatus(status -> status.isError(),
//                        clientResponse -> clientResponse.bodyToMono(String.class)
//                                .flatMap(errorBody ->
//                                        Mono.error(new RuntimeException("Gemini API Error: " + errorBody))
//                                )
//                )
//                .bodyToMono(String.class)
//                .block();
//
//        return extractCategory(response);
//    }
//
//    private String extractCategory(String response) {
//        if (response == null) return null;
//
//        // Simple JSON text extraction
//        try {
//            int textIndex = response.indexOf("\"text\":");
//            if (textIndex == -1) return null;
//
//            String afterText = response.substring(textIndex + 7);
//            String category = afterText.split("\"")[1];
//
//            return category.trim().toUpperCase();
//        } catch (Exception e) {
//            return null;
//        }
//    }
//}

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

