package com.example.rag.dto;

public record IngestRequest(
                String content,
                String source,
                Integer chunkSize,
                Integer overlap,
                Boolean extractMetadata) {
}
