package com.example.rag.dto;

public record QueryRequest(
                String question,
                Integer topK,
                String filterExpression) {
}
