package com.eafonasyev.weather.repository;

import com.eafonasyev.weather.entity.WeatherRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.time.LocalDate;
import java.util.Optional;

public interface WeatherRecordsRepository extends JpaRepository<WeatherRecord,Long>, JpaSpecificationExecutor<WeatherRecord> {
    // Boolean existByDate(LocalDate  date);
    Optional<WeatherRecord> findByDate(LocalDate date);
}
