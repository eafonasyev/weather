package com.eafonasyev.weather.service;

import com.eafonasyev.weather.dto.WeatherRecordRequest;
import com.eafonasyev.weather.dto.WeatherRecordResponse;
import com.eafonasyev.weather.enums.WeatherConditions;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;

public interface WeatherRecordService {
    WeatherRecordResponse create (WeatherRecordRequest request );
    Page<WeatherRecordResponse> getAll(
            LocalDate dateFrom,
            LocalDate dateTo,
            WeatherConditions conditions,
            Double minTemp,
            Double maxTemp,
            Pageable pageable);
    WeatherRecordResponse getById(Long id);
    WeatherRecordResponse getToday();
    WeatherRecordResponse update(Long id, WeatherRecordRequest request);
    void delete(Long id);



}
