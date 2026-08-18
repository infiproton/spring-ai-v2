package com.infiproton.ai.service;

import com.infiproton.ai.advisors.TravelRAGAdvisor;
import com.infiproton.ai.dto.ChatRequest;
import com.infiproton.ai.dto.ChatResponse;
import com.infiproton.ai.tools.ContactTools;
import com.infiproton.ai.tools.WeatherTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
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
    private final ChatClient chatClient;

    @Value("classpath:prompts/travel-system-prompt.st")
    private Resource systemPromptTemplate;

    private final ChatMemory chatMemory;
    private final WeatherTools weatherTools;
    private final ContactTools contactTools;
    private final VectorStore vectorStore;
    private final TravelRAGAdvisor travelRAGAdvisor;
    private final ToolCallbackProvider mcpToolProvider;

    public Flux<String> stream(ChatRequest chatRequest) {
        return chatClient.prompt().user(chatRequest.getMessage())
                .stream()
                .content();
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

        Prompt prompt = new Prompt(
                systemMessage,
                new UserMessage(chatRequest.getMessage())
        );

        // Generate a conversation Id if one is not provided
        String conversationId = chatRequest.getConversationId() == null?
                UUID.randomUUID().toString(): chatRequest.getConversationId();

        String aiResponse =  chatClient.prompt(prompt)
                .advisors( advisorSpec ->
                        advisorSpec.advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                                .param(ChatMemory.CONVERSATION_ID, conversationId)
                        )
                .advisors(travelRAGAdvisor)
                .tools(weatherTools, contactTools, mcpToolProvider)
                .call()
                .content();
        return new ChatResponse(conversationId, aiResponse);
    }
}
