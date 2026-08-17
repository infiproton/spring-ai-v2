package com.infiproton.flight.service;

import com.infiproton.flight.model.Flight;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    public List<Flight> searchFlights(String from, String to) {

        return List.of(

                Flight.builder()
                        .flightNumber("AI101")
                        .airline("Air India")
                        .from(from)
                        .to(to)
                        .departureTime("09:30")
                        .arrivalTime("18:15")
                        .price(65000)
                        .build(),

                Flight.builder()
                        .flightNumber("SQ402")
                        .airline("Singapore Airlines")
                        .from(from)
                        .to(to)
                        .departureTime("12:45")
                        .arrivalTime("21:20")
                        .price(72000)
                        .build(),

                Flight.builder()
                        .flightNumber("EK510")
                        .airline("Emirates")
                        .from(from)
                        .to(to)
                        .departureTime("23:15")
                        .arrivalTime("08:30")
                        .price(69000)
                        .build()
        );
    }
}
