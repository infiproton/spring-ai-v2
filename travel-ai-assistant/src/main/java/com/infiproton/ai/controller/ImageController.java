package com.infiproton.ai.controller;

import com.infiproton.ai.dto.ChatRequest;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.service.ImageUnderstandingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/images")
@RequiredArgsConstructor
public class ImageController {
    private final ImageUnderstandingService imageUnderstandingService;

    @PostMapping("/analyze")
    public ChatResponse analyze(@RequestBody ChatRequest chatRequest) {
        String answer = imageUnderstandingService.analyzeImage(chatRequest);
        return new ChatResponse("", answer);
    }

}
