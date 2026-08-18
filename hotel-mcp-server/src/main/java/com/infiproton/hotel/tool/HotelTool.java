package com.infiproton.hotel.tool;

import com.infiproton.hotel.model.Hotel;
import com.infiproton.hotel.service.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class HotelTool {
    private final HotelService hotelService;

    @Tool(description = "Search available hotels in a city")
    public List<Hotel> searchHotels(String city) {
        return hotelService.searchHotels(city);
    }
}
