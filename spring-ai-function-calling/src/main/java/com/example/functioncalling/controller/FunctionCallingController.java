package com.example.functioncalling.controller;

import com.example.functioncalling.dto.ChatRequest;
import com.example.functioncalling.dto.ChatResponse;
import com.example.functioncalling.service.FunctionCallingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/functions")
@RequiredArgsConstructor
public class FunctionCallingController {

    private final FunctionCallingService functionCallingService;

    @PostMapping("/chat")
    public ResponseEntity<ChatResponse> chat(@RequestBody ChatRequest request) {
        String response = functionCallingService.chat(request.message());
        return ResponseEntity.ok(new ChatResponse(response, "all"));
    }

    @PostMapping("/weather")
    public ResponseEntity<ChatResponse> weatherChat(@RequestBody ChatRequest request) {
        String response = functionCallingService.chatWithWeatherOnly(request.message());
        return ResponseEntity.ok(new ChatResponse(response, "weather"));
    }

    @PostMapping("/calculator")
    public ResponseEntity<ChatResponse> calculatorChat(@RequestBody ChatRequest request) {
        String response = functionCallingService.chatWithCalculatorOnly(request.message());
        return ResponseEntity.ok(new ChatResponse(response, "calculator"));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Function Calling service is running!");
    }
}
