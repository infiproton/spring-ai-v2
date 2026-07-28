package com.infiproton.ai.controller;

import com.infiproton.ai.dto.ChatRequest;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.service.TravelChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatController {
    private final TravelChatService travelChatService;

    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest chatRequest) {
        return travelChatService.chat(chatRequest);
    }
}
