package com.infiproton.ai.cache;

public record CacheDecision(boolean cacheable, String reason) {
}
