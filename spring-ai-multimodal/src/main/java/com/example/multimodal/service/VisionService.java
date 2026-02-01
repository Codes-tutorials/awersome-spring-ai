package com.example.multimodal.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.model.Media;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import org.springframework.util.MimeTypeUtils;

import java.net.URL;
import java.util.List;

@Service
public class VisionService {

    private final ChatClient chatClient;

    public VisionService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("You are a helpful assistant that can analyze images and provide detailed descriptions.")
                .build();
    }

    public String analyzeImageFromUrl(String imageUrl, String question) {
        try {
            UserMessage userMessage = new UserMessage(
                    question != null ? question : "Describe this image in detail.",
                    new Media(MimeTypeUtils.IMAGE_JPEG, new URL(imageUrl)));

            return chatClient.prompt()
                    .messages(userMessage)
                    .call()
                    .content();
        } catch (Exception e) {
            throw new RuntimeException("Failed to analyze image from URL: " + e.getMessage(), e);
        }
    }

    public String analyzeImageFromBytes(byte[] imageData, String mimeType, String question) {
        Media imageMedia = new Media(MimeType.valueOf(mimeType), imageData);

        UserMessage userMessage = new UserMessage(
                question != null ? question : "Describe this image in detail.",
                imageMedia);

        return chatClient.prompt()
                .messages(userMessage)
                .call()
                .content();
    }

    public String extractTextFromImage(String imageUrl) {
        return analyzeImageFromUrl(imageUrl,
                "Extract and transcribe all text visible in this image. Format it clearly.");
    }

    public String identifyObjects(String imageUrl) {
        return analyzeImageFromUrl(imageUrl,
                "List all objects, people, or items visible in this image with brief descriptions.");
    }

    public String compareImages(String imageUrl1, String imageUrl2) {
        try {
            UserMessage userMessage = new UserMessage(
                    "Compare these two images. Describe their similarities and differences.",
                    List.of(
                            new Media(MimeTypeUtils.IMAGE_JPEG, new URL(imageUrl1)),
                            new Media(MimeTypeUtils.IMAGE_JPEG, new URL(imageUrl2))));

            return chatClient.prompt()
                    .messages(userMessage)
                    .call()
                    .content();
        } catch (Exception e) {
            throw new RuntimeException("Failed to compare images: " + e.getMessage(), e);
        }
    }
}
