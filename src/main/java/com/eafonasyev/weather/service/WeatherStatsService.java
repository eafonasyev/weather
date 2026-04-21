package com.eafonasyev.weather.service;

import com.eafonasyev.weather.dto.WeatherStatsResponse;

import java.time.LocalDate;

public interface WeatherStatsService {
    WeatherStatsResponse getStats(LocalDate dateFrom,LocalDate dateTo);
}

