package com.infiproton.flight.tool;

import com.infiproton.flight.model.Flight;
import com.infiproton.flight.service.FlightService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FlightTool {
    private final FlightService flightService;

    @Tool(description = "Search available flights between two cities")
    public List<Flight> searchFlights(String from, String to) {
        return flightService.searchFlights(from, to);
    }
}
