package com.infiproton.flight.config;

import com.infiproton.flight.tool.FlightTool;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MCPConfig {


    @Bean
    ToolCallbackProvider toolCallbackProvider(FlightTool flightTool) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(flightTool)
                .build();
    }
}
