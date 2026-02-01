package com.example.structuredoutput.model;

public record Sentiment(
        String text,
        String sentiment,
        Double confidenceScore,
        String reasoning) {
}
