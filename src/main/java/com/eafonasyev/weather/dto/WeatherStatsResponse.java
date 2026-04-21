package com.eafonasyev.weather.dto;

import com.eafonasyev.weather.enums.WeatherConditions;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
@Builder
public class WeatherStatsResponse {
    private LocalDate periodFrom;
    private LocalDate periodTo;
    private Long totalRecords;
    private Double avgTemperature;
    private Double maxTemperature;
    private Double minTemperature;
    private Double avgHumidity;
    private Map<WeatherConditions, Long> conditionBreakdown;
    private LocalDate warmestDay;
    private LocalDate coldestDay;
}