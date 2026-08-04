package com.infiproton.ai.model;

public record WeatherResult(String city,
                            String date,
                            String temperature,
                            String condition) {
}
