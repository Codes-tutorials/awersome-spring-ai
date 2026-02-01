package com.example.imagegeneration.service;

import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Service;

@Service
public class ImageGenerationService {

    private final ImageModel imageModel;

    public ImageGenerationService(ImageModel imageModel) {
        this.imageModel = imageModel;
    }

    public String generateImage(String prompt) {
        ImageResponse response = imageModel.call(new ImagePrompt(prompt));
        return response.getResult().getOutput().getUrl();
    }

    public String generateImageWithOptions(String prompt, String size, String quality, String style) {
        OpenAiImageOptions options = OpenAiImageOptions.builder()
                .withModel("dall-e-3")
                .withN(1)
                .withHeight(parseHeight(size))
                .withWidth(parseWidth(size))
                .withQuality(quality != null ? quality : "standard")
                .withStyle(style != null ? style : "vivid")
                .build();

        ImageResponse response = imageModel.call(new ImagePrompt(prompt, options));
        return response.getResult().getOutput().getUrl();
    }

    public String generateImageWithRetry(String prompt) {
        // Enhanced prompt for better results
        String enhancedPrompt = "High quality, detailed, professional: " + prompt;
        return generateImage(enhancedPrompt);
    }

    private int parseWidth(String size) {
        if (size == null)
            return 1024;
        return switch (size) {
            case "1024x1024" -> 1024;
            case "1792x1024" -> 1792;
            case "1024x1792" -> 1024;
            default -> 1024;
        };
    }

    private int parseHeight(String size) {
        if (size == null)
            return 1024;
        return switch (size) {
            case "1024x1024" -> 1024;
            case "1792x1024" -> 1024;
            case "1024x1792" -> 1792;
            default -> 1024;
        };
    }
}
