package com.infiproton.ai.gateway;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.function.Consumer;

@Service
@Slf4j
@RequiredArgsConstructor
public class AIGatewayService {
    private final ChatClient chatClient;

    public String chat(Prompt prompt, Consumer<ChatClient.AdvisorSpec> advisorConfigurer, Object... tools) {

        log.info("==================================================");
        log.info("AI Gateway - Processing AI Request");
        log.info("==================================================");

        long startTime = System.currentTimeMillis();

        String response = chatClient.prompt(prompt)
                .advisors(advisorConfigurer)
                .tools(tools)
                .call()
                .content();

        long duration = System.currentTimeMillis() - startTime;

        log.info("AI Gateway - Request completed in {} ms", duration);
        log.info("==================================================");

        return response;
    }

    public <T> T chatForEntity(Prompt prompt, Class<T> responseType) {
        log.info("==================================================");
        log.info("AI Gateway - Processing Structured AI Request");
        log.info("==================================================");

        long startTime = System.currentTimeMillis();
        T response = chatClient.prompt(prompt)
                .call()
                .entity(responseType);

        long duration = System.currentTimeMillis() - startTime;

        log.info("AI Gateway - Structured response completed in {} ms", duration);
        log.info("==================================================");
        return response;
    }

    public Flux<String> stream(String message) {
        log.info("==================================================");
        log.info("AI Gateway - Starting Streaming Response");
        log.info("==================================================");
        return chatClient.prompt().user(message)
                .stream()
                .content();
    }
}
