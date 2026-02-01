package com.example.multimodal.dto;

public record ComparisonResponse(
        String imageUrl1,
        String imageUrl2,
        String comparison) {
}
