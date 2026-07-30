package com.infiproton.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ItineraryDay {
    private int day;
    private List<String> attractions;
    private String food;
}
