package com.example.rag.dto;

public record IngestResponse(
        String message,
        int chunksCreated,
        String source) {
}
