package com.infiproton.ai.cache;

import com.github.benmanes.caffeine.cache.Cache;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ResponseCacheService {
    private final Cache<String, String> aiResponseCache;

    public String get(String key) {
        String cacheKey = createCacheKey(key);
        log.info("Using Cache key: {}", cacheKey);

        String response = aiResponseCache.getIfPresent(cacheKey);
        if (response == null) {
            log.info("Cache MISS");
        } else {
            log.info("Cache HIT");
        }
        return response;
    }

    public void put(String key, String response) {
        String cacheKey = createCacheKey(key);
        log.info("Using Cache key: {}", cacheKey);
        aiResponseCache.put(cacheKey, response);
    }

    private String createCacheKey(String request){
        return request.toLowerCase().trim();
    }
}
