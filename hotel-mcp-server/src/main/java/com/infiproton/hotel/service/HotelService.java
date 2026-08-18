package com.infiproton.hotel.service;

import com.infiproton.hotel.model.Hotel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HotelService {

    public List<Hotel> searchHotels(String city) {
        return List.of(
                new Hotel(
                        "APA Hotel Shibuya",
                        city,
                        14500,
                        4.6,
                        12
                ),

                new Hotel(
                        "Tokyo Grand Hotel",
                        city,
                        9800,
                        4.4,
                        8
                ),

                new Hotel(
                        "Shinjuku Washington",
                        city,
                        7600,
                        4.1,
                        25
                )
        );
    }
}
