package com.infiproton.ai.guardrails;

import com.infiproton.ai.gateway.AIGatewayService;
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
public class PolicyEngineService {
    private final AIGatewayService gatewayService;

    @Value("classpath:prompts/policy-engine-prompt.st")
    private Resource policyPrompt;

    public PolicyDecision evaluate(String request) {
        PromptTemplate promptTemplate = new PromptTemplate(policyPrompt);
        Message message = promptTemplate.createMessage(Map.of("request", request));
        Prompt prompt = new Prompt(message);

        return gatewayService.chatForEntity(prompt, PolicyDecision.class);
    }
}
