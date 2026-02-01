package com.example.imagegeneration.controller;

import com.example.imagegeneration.dto.ImageRequest;
import com.example.imagegeneration.dto.ImageResponse;
import com.example.imagegeneration.service.ImageGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/images")
@RequiredArgsConstructor
public class ImageGenerationController {

    private final ImageGenerationService imageGenerationService;

    @PostMapping("/generate")
    public ResponseEntity<ImageResponse> generateImage(@RequestBody ImageRequest request) {
        String imageUrl = imageGenerationService.generateImage(request.prompt());
        return ResponseEntity.ok(new ImageResponse(
                request.prompt(),
                imageUrl,
                "1024x1024",
                "standard",
                "vivid"));
    }

    @PostMapping("/generate/custom")
    public ResponseEntity<ImageResponse> generateCustomImage(@RequestBody ImageRequest request) {
        String size = request.size() != null ? request.size() : "1024x1024";
        String quality = request.quality() != null ? request.quality() : "standard";
        String style = request.style() != null ? request.style() : "vivid";

        String imageUrl = imageGenerationService.generateImageWithOptions(
                request.prompt(), size, quality, style);

        return ResponseEntity.ok(new ImageResponse(
                request.prompt(),
                imageUrl,
                size,
                quality,
                style));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Image Generation service is running!");
    }
}
