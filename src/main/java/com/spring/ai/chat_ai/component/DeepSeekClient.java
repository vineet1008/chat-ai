package com.spring.ai.chat_ai.component;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Component
public class DeepSeekClient {

    private final OkHttpClient httpClient;
    private final Gson gson;

    @Value("${deepseek.api-key}")
    private String apiKey;

    @Value("${deepseek.base-url:https://api.deepseek.com/v1/chat/completions}")
    private String apiUrl;

    @Value("${deepseek.model:deepseek-chat}")
    private String model;

    public DeepSeekClient() {
        // Configure OkHttpClient with sensible timeouts for AI generation
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(10, TimeUnit.SECONDS)
                .writeTimeout(10, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .build();
        this.gson = new Gson();
    }

    public String generate(String userPrompt) throws IOException {
        // 1. Build the JSON request payload manually for DeepSeek API
        JsonObject requestBodyJson = new JsonObject();
        requestBodyJson.addProperty("model", model);
        requestBodyJson.addProperty("temperature", 0.7);

        JsonArray messagesArray = new JsonArray();
        JsonObject messageObject = new JsonObject();
        messageObject.addProperty("role", "user");
        messageObject.addProperty("content", userPrompt);
        messagesArray.add(messageObject);
        requestBodyJson.add("messages", messagesArray);

        RequestBody body = RequestBody.create(
                requestBodyJson.toString(), 
                MediaType.get("application/json; charset=utf-8")
        );

        // 2. Build the network request with authorization headers
        Request request = new Request.Builder()
                .url(apiUrl)
                .addHeader("Authorization", "Bearer " + apiKey)
                .post(body)
                .build();

        // 3. Execute request and parse the response text safely
        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                // CRITICAL: .string() extracts the actual text, body().toString() does not!
                String errorBodyText = (response.body() != null) ? response.body().string() : "No error body available";

                System.err.println("--- OPENROUTER ERROR DETAILS ---");
                System.err.println(errorBodyText);
                System.err.println("--------------------------------");

                throw new IOException("OpenRouter API error: " + response.code() + " - " + errorBodyText);
            }

            // ... your standard code to parse successful JSON responses

            String responseString = response.body().string();
            JsonObject responseObject = gson.fromJson(responseString, JsonObject.class);
            
            // Navigate the standard OpenAI/DeepSeek JSON structure: choices[0].message.content
            return responseObject.getAsJsonArray("choices")
                    .get(0).getAsJsonObject()
                    .getAsJsonObject("message")
                    .get("content").getAsString();
        }
    }
}