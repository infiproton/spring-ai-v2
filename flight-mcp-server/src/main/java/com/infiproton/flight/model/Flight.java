package com.infiproton.flight.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Flight {
    private String flightNumber;
    private String airline;
    private String from;
    private String to;
    private String departureTime;
    private String arrivalTime;
    private double price;
}
