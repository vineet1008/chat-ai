package com.spring.ai.chat_ai.component;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@Component
public class ChatAIClient {

    private static final MediaType JSON_MEDIA_TYPE = MediaType.parse("application/json; charset=utf-8");

    private final OkHttpClient httpClient;
    private final Gson gson;

    @Value("${ai.api-key}")
    private String apiKey;

    // Default DeepSeek chat completion endpoint
    @Value("${ai.base-url}")
    private String apiUrl;

    @Value("${ai.model}")
    private String model;

    public ChatAIClient() {
        // Configure OkHttpClient with sensible timeouts for LLM streaming/generation
        this.httpClient = new OkHttpClient.Builder()
                .connectTimeout(15, TimeUnit.SECONDS)
                .writeTimeout(15, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .build();
        this.gson = new Gson();
    }

    public String generate(String userPrompt) throws IOException {
        // 1. Build the JSON request payload
        JsonObject requestBodyJson = new JsonObject();
        requestBodyJson.addProperty("model", model);
        requestBodyJson.addProperty("temperature", 0.7);

        JsonArray messagesArray = new JsonArray();
        JsonObject messageObject = new JsonObject();
        messageObject.addProperty("role", "user");
        messageObject.addProperty("content", userPrompt);
        messagesArray.add(messageObject);
        requestBodyJson.add("messages", messagesArray);

        // Compatible with both OkHttp 3.x and 4.x
        RequestBody body = RequestBody.create(JSON_MEDIA_TYPE, requestBodyJson.toString());

        // 2. Build the HTTP request
        Request request = new Request.Builder()
                .url(apiUrl)
                .addHeader("Authorization", "Bearer " + apiKey)
                .addHeader("Content-Type", "application/json")
                .post(body)
                .build();

        // 3. Execute request and safely parse the response
        try (Response response = httpClient.newCall(request).execute()) {
            ResponseBody responseBody = response.body();
            String responseString = (responseBody != null) ? responseBody.string() : "";

            if (!response.isSuccessful()) {
                System.err.println("--- API ERROR (" + response.code() + ") ---");
                System.err.println(responseString);
                System.err.println("----------------------------------");
                throw new IOException("API call failed with status code " + response.code() + ": " + responseString);
            }

            if (responseString.isEmpty()) {
                throw new IOException("Received empty response body from API.");
            }
            System.out.println(responseString);
            JsonObject responseObject = gson.fromJson(responseString, JsonObject.class);

            // 4. Safe navigation to prevent NPE / IndexOutOfBounds errors
            if (responseObject.has("choices")) {
                JsonArray choices = responseObject.getAsJsonArray("choices");
                if (choices != null && choices.size() > 0) {
                    JsonObject firstChoice = choices.get(0).getAsJsonObject();
                    if (firstChoice.has("message")) {
                        JsonObject message = firstChoice.getAsJsonObject("message");
                        JsonElement content = message.get("content");
                        if (content != null && !content.isJsonNull()) {
                            return content.getAsString();
                        }
                    }
                }
            }

            throw new IOException("Unexpected API response structure: " + responseString);
        }
    }
}