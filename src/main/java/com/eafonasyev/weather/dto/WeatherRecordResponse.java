package com.eafonasyev.weather.dto;

import com.eafonasyev.weather.enums.WeatherConditions;
import lombok.Data;

import java.time.LocalDate;

@Data
public class WeatherRecordResponse {
    private Long id;

    private LocalDate date;
    private Double temperature;
    private Double feelsLike;
    private Integer humidity;
    private Double windSpeed;
    private WeatherConditions condition;
    private String description;
}
