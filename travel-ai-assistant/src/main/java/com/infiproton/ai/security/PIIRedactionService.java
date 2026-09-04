package com.infiproton.ai.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class PIIRedactionService {

    private final List<RedactionRule> redactionRules;

    public String sanitize(String request) {

        log.info("====================================");
        log.info("PII Redaction");

        log.info("Original Request:\n{}", request);

        String sanitized = request;
        for(RedactionRule rule: redactionRules) {
            sanitized = rule.redact(sanitized);
        }
        log.info("Sanitized Request:\n{}", sanitized);
        return sanitized;
    }
}
