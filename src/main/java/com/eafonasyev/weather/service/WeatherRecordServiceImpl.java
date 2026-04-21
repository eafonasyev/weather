package com.eafonasyev.weather.service;

import com.eafonasyev.weather.dto.WeatherRecordRequest;
import com.eafonasyev.weather.dto.WeatherRecordResponse;
import com.eafonasyev.weather.dto.WeatherStatsResponse;
import com.eafonasyev.weather.entity.WeatherRecord;
import com.eafonasyev.weather.enums.WeatherConditions;
import com.eafonasyev.weather.exception.DuplicateDateException;
import com.eafonasyev.weather.exception.RecordNotFoundException;
import com.eafonasyev.weather.mapper.WeatherMapper;
import com.eafonasyev.weather.repository.WeatherRecordSpecification;
import com.eafonasyev.weather.repository.WeatherRecordsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;


@Service
@RequiredArgsConstructor
public class WeatherRecordServiceImpl implements WeatherRecordService {
    private final WeatherRecordsRepository repository;
    private final WeatherMapper mapper;
    @Override
    @Transactional
    public WeatherRecordResponse create(WeatherRecordRequest request) {
       // if (repository.existByDate(request.getDate())){
      //      throw  new DuplicateDateException(request.getDate());
       // }
        WeatherRecord record = mapper.toEntity(request);
        WeatherRecord saved = repository.save(record);
        return mapper.toResponse(saved);
    }

    @Override
    public Page<WeatherRecordResponse> getAll(LocalDate dateFrom,
                                              LocalDate dateTo,
                                              WeatherConditions conditions,
                                              Double minTemp,
                                              Double maxTemp,
                                              Pageable pageable) {
        Specification<WeatherRecord> spec = Specification
                .where(WeatherRecordSpecification.dateFrom(dateFrom))
                .and(WeatherRecordSpecification.dateTo(dateTo))
                .and(WeatherRecordSpecification.hasCondition(conditions))
                .and(WeatherRecordSpecification.minTemp(minTemp))
                .and(WeatherRecordSpecification.maxTemp(maxTemp));

        return repository.findAll(spec,pageable).map(mapper::toResponse);
    }

    @Override
    public WeatherRecordResponse getById(Long id) {
        WeatherRecord record = repository.findById(id).orElseThrow(()-> new RecordNotFoundException(id));
        return mapper.toResponse(record);
    }

    @Override
    public WeatherRecordResponse getToday() {
        WeatherRecord record = repository.findByDate(LocalDate.now()).orElseThrow(()-> new RecordNotFoundException("today"));
        return mapper.toResponse(record);
    }

    @Override
    @Transactional
    public WeatherRecordResponse update(Long id, WeatherRecordRequest request) {
        WeatherRecord record = repository.findById(id).orElseThrow(()-> new RecordNotFoundException(id));
        mapper.updateEntityFromRequest(request,record);
        WeatherRecord update = repository.save(record);
        return mapper.toResponse(update);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
