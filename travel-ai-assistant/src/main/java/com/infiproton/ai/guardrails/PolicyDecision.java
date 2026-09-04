package com.infiproton.ai.guardrails;

public record PolicyDecision(boolean allowed, String reason) {
}
