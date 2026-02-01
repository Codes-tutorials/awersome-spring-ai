package com.example.imagegeneration.dto;

public record ImageRequest(
        String prompt,
        String size,
        String quality,
        String style) {
}
