package com.infiproton.ai.cache;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CachePolicyEngine {
    private final ChatClient chatClient;

    @Value("classpath:prompts/cache-policy-prompt.st")
    private Resource promptTemplate;

    public CacheDecision evaluate(String request) {
        PromptTemplate template = new PromptTemplate(promptTemplate);
        Message message = template.createMessage(Map.of("request", request));
        Prompt prompt = new Prompt(message);
        return chatClient.prompt(prompt)
                .call()
                .entity(CacheDecision.class);
    }
}
