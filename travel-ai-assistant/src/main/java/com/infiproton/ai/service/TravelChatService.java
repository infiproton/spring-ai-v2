package com.infiproton.ai.service;

import com.infiproton.ai.advisors.TravelRAGAdvisor;
import com.infiproton.ai.dto.ChatRequest;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.gateway.AIGatewayService;
import com.infiproton.ai.guardrails.GuardrailService;
import com.infiproton.ai.guardrails.PolicyDecision;
import com.infiproton.ai.security.PIIRedactionService;
import com.infiproton.ai.tools.ContactTools;
import com.infiproton.ai.tools.WeatherTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TravelChatService {
    @Value("classpath:prompts/travel-system-prompt.st")
    private Resource systemPromptTemplate;

    private final ChatMemory chatMemory;
    private final WeatherTools weatherTools;
    private final ContactTools contactTools;
    private final TravelRAGAdvisor travelRAGAdvisor;
    private final ToolCallbackProvider mcpToolProvider;
    private final AIGatewayService aiGatewayService;
    private final GuardrailService guardrailService;
    private final PIIRedactionService piiRedactionService;

    public Flux<String> stream(ChatRequest chatRequest) {
        return aiGatewayService.stream(chatRequest.getMessage());
    }

    public ChatResponse chat(ChatRequest chatRequest) {

        PromptTemplate promptTemplate = new PromptTemplate(systemPromptTemplate);

        Message systemMessage = promptTemplate.createMessage(
                Map.of(
                        "attractionsPerDay", 3,
                        "foodsPerDay", 2,
                        "maxWords", 50
                )
        );

        PolicyDecision decision = guardrailService.validateRequest(chatRequest.getMessage());
        if(!decision.allowed()) {
            return new ChatResponse("", decision.reason());
        }
        String sanitizedMessage = piiRedactionService.sanitize(chatRequest.getMessage());

        Prompt prompt = new Prompt(
                systemMessage,
                new UserMessage(sanitizedMessage)
        );

        // Generate a conversation Id if one is not provided
        String conversationId = chatRequest.getConversationId() == null ?
                UUID.randomUUID().toString() : chatRequest.getConversationId();

        String aiResponse = aiGatewayService.chat(prompt,
                advisorSpec -> advisorSpec
                        .advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                        .param(ChatMemory.CONVERSATION_ID, conversationId)
                        .advisors(travelRAGAdvisor)
                ,
                weatherTools, contactTools, mcpToolProvider);

        return new ChatResponse(conversationId, aiResponse);
    }
}
