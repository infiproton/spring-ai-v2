package com.infiproton.hotel.config;

import com.infiproton.hotel.tool.HotelTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MCPConfig {

    @Bean
    ToolCallbackProvider toolCallbackProvider(HotelTool hotelTool) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(hotelTool)
                .build();
    }
}
