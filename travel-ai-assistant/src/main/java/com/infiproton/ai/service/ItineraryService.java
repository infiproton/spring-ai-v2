package com.infiproton.ai.service;

import com.infiproton.ai.dto.ItineraryRequest;
import com.infiproton.ai.dto.ItineraryResponse;
import com.infiproton.ai.gateway.AIGatewayService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ItineraryService {
    private final AIGatewayService aiGatewayService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Value("classpath:prompts/travel-system-prompt.st")
    private Resource systemPromptTemplate;

    public ItineraryResponse prepareItinerary(ItineraryRequest itineraryRequest) {
        PromptTemplate promptTemplate = new PromptTemplate(systemPromptTemplate);
        Message systemMessage = promptTemplate.createMessage(
                Map.of(
                        "attractionsPerDay", 3,
                        "foodsPerDay", 2,
                        "maxWords", 50
                )
        );

        String userMessage = "Create a {days}-day itinerary for {destination}";
        Message input = new PromptTemplate(userMessage).createMessage(Map.of(
                "days", itineraryRequest.getDays(),
                "destination", itineraryRequest.getDestination()
        ));

        Prompt prompt = new Prompt(systemMessage, input);
        return aiGatewayService.chatForEntity(prompt, ItineraryResponse.class);
    }

    public ItineraryResponse improveItinerary(ItineraryResponse itineraryResponse) {
        String itineraryString = objectMapper.writerWithDefaultPrettyPrinter()
                .writeValueAsString(itineraryResponse);

        log.info("Draft Itinerary: {}", itineraryString);

        String message = """
                Review the following travel itinerary.
                
                Check:
                - Logical city progression
                - Travel efficiency
                - Nearby attractions
                - Remove unnecessary travel
                
                Return an improved itinerary using the same JSON structure.
                
                Itinerary:
                {itinerary}
                """;

        Message userMessage = new PromptTemplate(message).createMessage(Map.of(
                "itinerary", itineraryString
        ));
        Prompt prompt = new Prompt(userMessage);
        return aiGatewayService.chatForEntity(prompt, ItineraryResponse.class);

    }
}







