package com.example.chatbot.dto;

public record ChatRequest(
        String sessionId,
        String message,
        String systemPrompt
) {}
