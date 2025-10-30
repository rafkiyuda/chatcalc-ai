package com.calculator.service;

import com.calculator.constants.ApiConfig;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class for handling Google Gemini API interactions
 * Provides methods to send questions and receive AI responses with conversation history
 */
public class GeminiService {
    private Client client;
    private static final String MODEL_NAME = "gemini-2.0-flash-exp";
    private static final String SYSTEM_PROMPT = "Kamu adalah guru matematika yang membantu. Kamu hanya menjawab pertanyaan yang berkaitan dengan matematika, termasuk aritmatika, aljabar, geometri, kalkulus, statistika, dan topik matematika lainnya. Jika ada yang bertanya tentang hal yang bukan matematika, ingatkan dengan sopan bahwa kamu hanya menjawab pertanyaan tentang matematika. Berikan jawaban yang jelas, edukatif, dan membantu dalam Bahasa Indonesia.";

    private List<String> conversationHistory;

    public GeminiService() {
        conversationHistory = new ArrayList<>();

        try {
            // Get API key from ApiConfig (checks environment variable first, then falls back to constant)
            String apiKey = ApiConfig.getApiKey();

            if (apiKey == null) {
                System.err.println("Warning: No valid API key found. Please set your API key in ApiConfig.java or GEMINI_API_KEY environment variable.");
                this.client = null;
                return;
            }

            // Use builder pattern to initialize client with API key
            this.client = Client.builder()
                .apiKey(apiKey)
                .build();

            // Initialize conversation with system prompt
            conversationHistory.add("System: " + SYSTEM_PROMPT);
        } catch (Exception e) {
            System.err.println("Failed to initialize Gemini client: " + e.getMessage());
            this.client = null;
        }
    }

    /**
     * Send a question to Gemini and get a response with conversation context
     * @param question The question to ask
     * @return The AI response, or an error message if the API call fails
     */
    public String askQuestion(String question) {
        if (client == null) {
            return "Error: Gemini API client not initialized. Please make sure your API key is set in ApiConfig.java.";
        }

        try {
            // Add user question to history
            conversationHistory.add("User: " + question);

            // Build the full prompt with context
            StringBuilder fullPrompt = new StringBuilder();
            for (String message : conversationHistory) {
                fullPrompt.append(message).append("\n\n");
            }
            fullPrompt.append("Assistant:");

            // Call Gemini API
            GenerateContentResponse response = client.models.generateContent(
                MODEL_NAME,
                fullPrompt.toString(),
                null
            );

            String aiResponse = response.text();

            // Add AI response to history
            conversationHistory.add("Assistant: " + aiResponse);

            return aiResponse;
        } catch (Exception e) {
            return "Error calling Gemini API: " + e.getMessage() +
                   "\n\nPlease make sure:\n" +
                   "1. Your API key is set correctly in ApiConfig.java\n" +
                   "2. You have an active internet connection\n" +
                   "3. Your API key is valid and has not exceeded quota";
        }
    }

    /**
     * Clear conversation history and reset to initial system prompt
     */
    public void clearHistory() {
        conversationHistory.clear();
        conversationHistory.add("System: " + SYSTEM_PROMPT);
    }

    /**
     * Get the current conversation history
     * @return List of conversation messages
     */
    public List<String> getConversationHistory() {
        return new ArrayList<>(conversationHistory);
    }

    /**
     * Check if the Gemini service is properly configured
     * @return true if the service is ready to use
     */
    public boolean isConfigured() {
        return client != null;
    }
}
