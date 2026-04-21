package com.eafonasyev.weather.mapper;
import com.eafonasyev.weather.dto.WeatherRecordRequest;
import com.eafonasyev.weather.dto.WeatherRecordResponse;                                                                                                      import com.eafonasyev.weather.entity.WeatherRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface WeatherMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    WeatherRecord toEntity(WeatherRecordRequest request);

    WeatherRecordResponse toResponse(WeatherRecord record);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    void updateEntityFromRequest(WeatherRecordRequest request, @MappingTarget WeatherRecord record);
}