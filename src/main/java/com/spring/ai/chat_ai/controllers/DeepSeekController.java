package com.spring.ai.chat_ai.controllers;

import com.spring.ai.chat_ai.component.DeepSeekClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.io.IOException;

@Controller
public class DeepSeekController {

    private final DeepSeekClient deepSeekClient;

    // Injecting your custom client bean directly
    public DeepSeekController(DeepSeekClient deepSeekClient) {
        this.deepSeekClient = deepSeekClient;
    }

    /**
     * Endpoint to generate text using DeepSeek on Java 8
     * Example: http://localhost:8080/ai/ask?prompt=Explain+polymorphism
     */
    @GetMapping("/ai/ask")
    @ResponseBody
    public ResponseEntity<String> askDeepSeek(@RequestParam("prompt") String prompt) {
        try {
            String aiResponse = this.deepSeekClient.generate(prompt);
            return ResponseEntity.ok(aiResponse);
        } catch (IOException e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to communicate with DeepSeek: " + e.getMessage());
        }
    }

    /**
     * Serves the main Thymeleaf user interface chat room
     * Route: http://localhost:8080/
     */
    @GetMapping("/")
    public String indexPage() {
        return "chat"; // Points to src/main/resources/templates/chat.html
    }
}