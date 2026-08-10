package com.infiproton.ai.controller;

import com.infiproton.ai.dto.ChatRequest;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.service.ImageGenerationService;
import com.infiproton.ai.service.ImageUnderstandingService;
import com.infiproton.ai.service.StabilityImageGenerationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/images")
@RequiredArgsConstructor
public class ImageController {
    private final ImageUnderstandingService imageUnderstandingService;
    private final ImageGenerationService imageGenerationService;
    private final StabilityImageGenerationService stabilityImageGenerationService;

    @GetMapping("/generate/stability")
    public ResponseEntity<byte[]> generateImageWithStability(@RequestParam String message) {
        byte[] imageBytes = stabilityImageGenerationService.generate(message);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(imageBytes);
    }

    @GetMapping("/generate")
    public ResponseEntity<byte[]> generateImage(@RequestParam String message) {
        byte[] imageBytes = imageGenerationService.generate(message);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(imageBytes);
    }

    @PostMapping("/analyze")
    public ChatResponse analyze(@RequestBody ChatRequest chatRequest) {
        String answer = imageUnderstandingService.analyzeImage(chatRequest);
        return new ChatResponse("", answer);
    }

}
