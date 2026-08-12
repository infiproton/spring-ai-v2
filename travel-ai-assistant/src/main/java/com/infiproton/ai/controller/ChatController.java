package com.infiproton.ai.controller;

import com.infiproton.ai.dto.ChatRequest;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.dto.ItineraryRequest;
import com.infiproton.ai.dto.ItineraryResponse;
import com.infiproton.ai.service.ItineraryService;
import com.infiproton.ai.service.TravelChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ChatController {
    private final TravelChatService travelChatService;
    private final ItineraryService itineraryService;
    private final ChatMemory chatMemory;

    @PostMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestBody ChatRequest request) {
        return travelChatService.stream(request);
    }


    @PostMapping("/chat")
    public ChatResponse chat(@RequestBody ChatRequest chatRequest) {
        return travelChatService.chat(chatRequest);
    }

    @PostMapping("/itinerary")
    public ItineraryResponse generateItinerary(@RequestBody ItineraryRequest itineraryRequest) {
        ItineraryResponse draftItinerary = itineraryService.prepareItinerary(itineraryRequest);
        return itineraryService.improveItinerary(draftItinerary);
    }

    @GetMapping("/memory")
    public List<Message> fetchMemory(@RequestParam String conversationId) {
        return chatMemory.get(conversationId);
    }
}
