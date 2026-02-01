package com.example.multimodal.controller;

import com.example.multimodal.dto.*;
import com.example.multimodal.service.VisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/vision")
@RequiredArgsConstructor
public class VisionController {

    private final VisionService visionService;

    @PostMapping("/analyze")
    public ResponseEntity<VisionResponse> analyzeImage(@RequestBody ImageUrlRequest request) {
        String analysis = visionService.analyzeImageFromUrl(request.imageUrl(), request.question());
        return ResponseEntity.ok(new VisionResponse(request.imageUrl(), analysis, "analysis"));
    }

    @PostMapping(value = "/analyze/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<VisionResponse> analyzeUploadedImage(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "question", required = false) String question) throws IOException {

        String mimeType = file.getContentType() != null ? file.getContentType() : "image/jpeg";
        String analysis = visionService.analyzeImageFromBytes(file.getBytes(), mimeType, question);
        return ResponseEntity.ok(new VisionResponse(file.getOriginalFilename(), analysis, "analysis"));
    }

    @PostMapping("/ocr")
    public ResponseEntity<VisionResponse> extractText(@RequestBody ImageUrlRequest request) {
        String text = visionService.extractTextFromImage(request.imageUrl());
        return ResponseEntity.ok(new VisionResponse(request.imageUrl(), text, "ocr"));
    }

    @PostMapping("/objects")
    public ResponseEntity<VisionResponse> identifyObjects(@RequestBody ImageUrlRequest request) {
        String objects = visionService.identifyObjects(request.imageUrl());
        return ResponseEntity.ok(new VisionResponse(request.imageUrl(), objects, "objects"));
    }

    @PostMapping("/compare")
    public ResponseEntity<ComparisonResponse> compareImages(@RequestBody ComparisonRequest request) {
        String comparison = visionService.compareImages(request.imageUrl1(), request.imageUrl2());
        return ResponseEntity.ok(new ComparisonResponse(
                request.imageUrl1(),
                request.imageUrl2(),
                comparison));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("Multimodal Vision service is running!");
    }
}
