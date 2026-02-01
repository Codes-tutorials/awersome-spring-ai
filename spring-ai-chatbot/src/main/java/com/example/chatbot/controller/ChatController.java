package com.example.chatbot.controller;

import com.example.chatbot.dto.ChatRequest;
import com.example.chatbot.dto.ChatResponse;
import com.example.chatbot.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        String sessionId = request.sessionId() != null ? request.sessionId() : UUID.randomUUID().toString();
        String response = chatService.chat(sessionId, request.message());
        return ResponseEntity.ok(new ChatResponse(sessionId, response));
    }

    @PostMapping("/custom")
    public ResponseEntity<ChatResponse> chatWithCustomPrompt(@RequestBody ChatRequest request) {
        String sessionId = request.sessionId() != null ? request.sessionId() : UUID.randomUUID().toString();
        String systemPrompt = request.systemPrompt() != null ? request.systemPrompt() : "You are a helpful assistant.";
        String response = chatService.chatWithSystemPrompt(sessionId, request.message(), systemPrompt);
        return ResponseEntity.ok(new ChatResponse(sessionId, response));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Chatbot service is running!");
    }
}
