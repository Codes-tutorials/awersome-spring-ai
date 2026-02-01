package com.example.imagegeneration.dto;

public record ImageResponse(
        String prompt,
        String imageUrl,
        String size,
        String quality,
        String style) {
}
