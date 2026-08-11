package com.infiproton.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AudioChatResponse {
    private String transcript;
    private String aiResponse;
}
