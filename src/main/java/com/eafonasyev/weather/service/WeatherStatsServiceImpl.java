package com.eafonasyev.weather.service;

import com.eafonasyev.weather.dto.WeatherStatsResponse;
import com.eafonasyev.weather.entity.WeatherRecord;
import com.eafonasyev.weather.enums.WeatherConditions;
import com.eafonasyev.weather.repository.WeatherRecordSpecification;
import com.eafonasyev.weather.repository.WeatherRecordsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WeatherStatsServiceImpl implements WeatherStatsService {

    private final WeatherRecordsRepository repository;

    @Override
    public WeatherStatsResponse getStats(LocalDate dateFrom, LocalDate dateTo) {
        List<WeatherRecord> records = repository.findAll(Specification
                .where(WeatherRecordSpecification.dateFrom(dateFrom))
                .and(WeatherRecordSpecification.dateTo(dateTo)));

        if (records.isEmpty()) {
            return WeatherStatsResponse.builder()
                    .periodFrom(dateFrom)
                    .periodTo(dateTo)
                    .totalRecords(0L)
                    .build();
        }
        // 3. Статистика по температуре — один проход стрима
        DoubleSummaryStatistics tempStats = records.stream()
                .mapToDouble(WeatherRecord::getTemperature)
                .summaryStatistics();
        // 4. Средняя влажность — фильтруем null (поле необязательное)
        OptionalDouble avgHumidity = records.stream()
                .filter(r -> r.getHumidity() != null)
                .mapToDouble(WeatherRecord::getHumidity)
                .average();
        // 5. Группировка по типу погоды
        Map<WeatherConditions, Long> breakdown = records.stream()
                .collect(Collectors.groupingBy(
                        WeatherRecord::getCondition,
                        Collectors.counting()
                ));

        // 6. Самый тёплый день
        LocalDate warmestDay = records.stream()
                .max(Comparator.comparingDouble(WeatherRecord::getTemperature))
                .map(WeatherRecord::getDate)
                .orElse(null);

        // 7. Самый холодный день
        LocalDate coldestDay = records.stream()
                .min(Comparator.comparingDouble(WeatherRecord::getTemperature))
                .map(WeatherRecord::getDate)
                .orElse(null);


        // 8. Собираем DTO через Builder
        return WeatherStatsResponse.builder()
                .periodFrom(dateFrom)
                .periodTo(dateTo)
                .totalRecords((long) records.size())
                .avgTemperature(tempStats.getAverage())
                .maxTemperature(tempStats.getMax())
                .minTemperature(tempStats.getMin())
                .avgHumidity(avgHumidity.isPresent() ? avgHumidity.getAsDouble()
                        : null)
                .conditionBreakdown(breakdown)
                .warmestDay(warmestDay)
                .coldestDay(coldestDay)
                .build();
    }

}

