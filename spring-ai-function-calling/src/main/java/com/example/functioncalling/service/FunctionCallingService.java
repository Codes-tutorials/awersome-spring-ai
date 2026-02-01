package com.example.functioncalling.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class FunctionCallingService {

    private final ChatClient chatClient;

    public FunctionCallingService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        You are a helpful assistant with access to real-time tools.
                        Use the available functions when appropriate to provide accurate information.
                        Always explain what tool you used and why.
                        """)
                .build();
    }

    public String chat(String message) {
        return chatClient.prompt()
                .user(message)
                .functions("getWeather", "calculate", "getCurrentDateTime")
                .call()
                .content();
    }

    public String chatWithWeatherOnly(String message) {
        return chatClient.prompt()
                .user(message)
                .functions("getWeather")
                .call()
                .content();
    }

    public String chatWithCalculatorOnly(String message) {
        return chatClient.prompt()
                .user(message)
                .functions("calculate")
                .call()
                .content();
    }
}
