package com.example.structuredoutput.controller;

import com.example.structuredoutput.dto.ExtractionRequest;
import com.example.structuredoutput.model.Event;
import com.example.structuredoutput.model.Person;
import com.example.structuredoutput.model.Product;
import com.example.structuredoutput.model.Sentiment;
import com.example.structuredoutput.service.StructuredOutputService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/extract")
@RequiredArgsConstructor
public class StructuredOutputController {

    private final StructuredOutputService structuredOutputService;

    @PostMapping("/person")
    public ResponseEntity<Person> extractPerson(@RequestBody ExtractionRequest request) {
        Person person = structuredOutputService.extractPerson(request.text());
        return ResponseEntity.ok(person);
    }

    @PostMapping("/event")
    public ResponseEntity<Event> extractEvent(@RequestBody ExtractionRequest request) {
        Event event = structuredOutputService.extractEvent(request.text());
        return ResponseEntity.ok(event);
    }

    @PostMapping("/product")
    public ResponseEntity<Product> extractProduct(@RequestBody ExtractionRequest request) {
        Product product = structuredOutputService.extractProduct(request.text());
        return ResponseEntity.ok(product);
    }

    @PostMapping("/sentiment")
    public ResponseEntity<Sentiment> analyzeSentiment(@RequestBody ExtractionRequest request) {
        Sentiment sentiment = structuredOutputService.analyzeSentiment(request.text());
        return ResponseEntity.ok(sentiment);
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Structured Output service is running!");
    }
}
