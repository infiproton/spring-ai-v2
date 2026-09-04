package com.infiproton.ai.guardrails;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class GuardrailService {
    private final PolicyEngineService policyEngineService;

    public PolicyDecision validateRequest(String request) {
        log.info("======================================");
        log.info("Guardrail - Validating Request");

        PolicyDecision decision = policyEngineService.evaluate(request);

        log.info("Allowed : {}", decision.allowed());
        if (!decision.allowed()) {
            log.warn("Blocked : {}", decision.reason());
        }
        log.info("======================================");
        return decision;
    }
}
