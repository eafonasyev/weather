package com.eafonasyev.weather.dto;

import com.eafonasyev.weather.enums.WeatherConditions;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class WeatherRecordRequest {

    @NotNull
    @PastOrPresent(message = "Only past or present")
    private LocalDate date;

    @NotNull
    @DecimalMin("-50")
    @DecimalMax("60")
    private Double temperature;

    @DecimalMin("-50")
    @DecimalMax("60")
    private  Double feelsLike;

    @Min(0)
    @Max(100)
    private Integer humidity;

    @DecimalMin("0")
    private Double windSpeed;

    @NotNull
    private WeatherConditions condition;

    @Size(max = 500)
    private String description;


}
