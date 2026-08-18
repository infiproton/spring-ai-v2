package com.infiproton.hotel.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Hotel {

    private String hotelName;

    private String city;

    private double pricePerNight;

    private double rating;

    private int availableRooms;
}
