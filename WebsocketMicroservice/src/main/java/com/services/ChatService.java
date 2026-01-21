package com.services;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class ChatService {

    private final Map<String, String> rules;
    private final WebClient webClient;

    @Value("${gemini.api.key:}")
    private String apiKey;

    public ChatService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();

        rules = new HashMap<>();

        rules.put("hello", "Hello! Welcome to the Energy Management System.");
        rules.put("hi", "Hi there! How can I help you today?");
        rules.put("login", "You can log in using the button in the top-right corner.");
        rules.put("password", "For security reasons, please contact an administrator to reset your password.");
        rules.put("admin", "I am connecting you to an admin. Please wait...");
        rules.put("help", "I can help with login, devices, consumption, billing, and alerts. Ask me anything!");
        rules.put("device", "To add or view your smart devices, navigate to the 'Devices' page in the main menu.");
        rules.put("consumption", "You can view your real-time and historical energy consumption charts on the Dashboard.");
        rules.put("bill", "Your estimated bill is calculated based on the hourly energy rates.");
        rules.put("cost", "Energy costs depend on your hourly usage. Check the history tab for details.");
        rules.put("alert", "If you receive a red overconsumption alert, try turning off high-power appliances immediately.");
        rules.put("problem", "If you are experiencing technical issues, please restart the application or contact support.");
        rules.put("contact", "You can email us at support@energy-system.com for further assistance.");
    }

    public String generateResponse(String message) {
        String lowerMsg = message.toLowerCase();

        // 1. Verificare Reguli
        for (Map.Entry<String, String> entry : rules.entrySet()) {
            if (lowerMsg.contains(entry.getKey())) {
                return entry.getValue();
            }
        }

        // 2. Fallback la AI dacă nu există regulă
        return callGeminiAI(message);
    }

    private String callGeminiAI(String prompt) {
        // Dacă nu avem cheie, returnăm o simulare
        if (apiKey == null || apiKey.trim().isEmpty() || apiKey.length() < 10) {
            return "AI Simulation (No Key): I see you are asking about '" + prompt + "'.";
        }

        // --- FIX CRITIC: Folosim modelul gemini-1.5-flash care este activ ---
        String geminiUrl =
                "https://generativelanguage.googleapis.com/v1/models/gemini-1.5-flash:generateContent?key="
                        + apiKey.trim();

        // Escapăm ghilimelele pentru a nu strica JSON-ul
        String escapedPrompt = prompt.replace("\"", "\\\"").replace("\n", " ");

        String requestBody = """
            {
              "contents": [{
                "parts": [{
                  "text": "Answer briefly as a customer support agent for an energy company. User asks: %s"
                }]
              }]
            }
            """.formatted(escapedPrompt);

        try {
            System.out.println("Calling Gemini AI (Model: gemini-1.5-flash)...");

            String response = webClient.post()
                    .uri(geminiUrl)
                    .header("Content-Type", "application/json")
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block(); // Blocăm firul de execuție (simplu pentru demo)

            return extractGeminiResponse(response);

        } catch (WebClientResponseException e) {
            // Logăm eroarea exactă de la Google (ex: Key invalid, Model not found)
            System.err.println("Gemini API Error: " + e.getStatusCode() + " " + e.getResponseBodyAsString());
            return "System: AI service is temporarily unavailable.";
        } catch (Exception e) {
            System.err.println("Gemini Internal Error: " + e.getMessage());
            return "System: I'm currently having trouble connecting to AI. Please try again later.";
        }
    }

    private String extractGeminiResponse(String json) {
        try {
            // Structura: candidates[0].content.parts[0].text
            String marker = "\"text\": \"";
            int start = json.indexOf(marker);
            if (start == -1) return "AI provided no text.";

            start += marker.length();
            int end = json.indexOf("\"", start);

            String rawText = json.substring(start, end);
            // Curățăm textul de caractere escape
            return rawText.replace("\\n", "\n").replace("\\\"", "\"");
        } catch (Exception e) {
            return "AI Response received but could not be parsed.";
        }
    }
}