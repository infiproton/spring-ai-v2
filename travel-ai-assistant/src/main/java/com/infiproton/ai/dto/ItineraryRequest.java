package com.infiproton.ai.dto;

import lombok.Data;

@Data
public class ItineraryRequest {
    private String destination;
    private int days;
}
