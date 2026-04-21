package com.eafonasyev.weather.controller;

import com.eafonasyev.weather.dto.WeatherRecordRequest;
import com.eafonasyev.weather.dto.WeatherRecordResponse;
import com.eafonasyev.weather.dto.WeatherStatsResponse;
import com.eafonasyev.weather.enums.WeatherConditions;
import com.eafonasyev.weather.exception.ApiResponse;
import com.eafonasyev.weather.service.WeatherRecordService;
import com.eafonasyev.weather.service.WeatherStatsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/records")
@RequiredArgsConstructor
public class WeatherRecordController {
    private final WeatherRecordService service;
    private final WeatherStatsService stats;

    @PostMapping
    public ResponseEntity<ApiResponse<WeatherRecordResponse>>
    create(@Valid @RequestBody WeatherRecordRequest request) {
        WeatherRecordResponse response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(response));
    }

    // GET /api/records/stats  ← ВЫШЕ /{id} !
    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<WeatherStatsResponse>> getStats(
            @RequestParam(required = false) LocalDate dateFrom,
            @RequestParam(required = false) LocalDate dateTo) {

        WeatherStatsResponse response = stats.getStats(dateFrom,
                dateTo);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/today")
    public ResponseEntity<ApiResponse<WeatherRecordResponse>> getToday() {
        WeatherRecordResponse response = service.getToday();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Page<WeatherRecordResponse>>> getAll(
            @RequestParam(required = false) LocalDate dateFrom,
            @RequestParam(required = false) LocalDate dateTo,
            @RequestParam(required = false) WeatherConditions con,
            @RequestParam(required = false) Double minTemp,
            @RequestParam(required = false) Double maxTemp,
            Pageable pageable
    ) {
        Page<WeatherRecordResponse> record = service.getAll(dateFrom, dateTo, con, minTemp, maxTemp, pageable);
        return ResponseEntity.ok(ApiResponse.success(record));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<WeatherRecordResponse>> getById(@PathVariable Long id) {
        WeatherRecordResponse response = service.getById(id);
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<WeatherRecordResponse>> update(@PathVariable Long id,
                                                                     @Valid
                                                                     @RequestBody WeatherRecordRequest request) {
        WeatherRecordResponse response = service.update(id, request);
        return ResponseEntity.ok(ApiResponse.success(response));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(
            @PathVariable Long id) {

        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

}
