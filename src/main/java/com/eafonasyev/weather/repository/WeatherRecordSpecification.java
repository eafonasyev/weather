package com.eafonasyev.weather.repository;

import com.eafonasyev.weather.entity.WeatherRecord;
import com.eafonasyev.weather.enums.WeatherConditions;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class WeatherRecordSpecification {

    public static Specification<WeatherRecord> dateFrom(LocalDate from){
        return (root, query, cb) ->
                from == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("date"), from);
    }
    public static Specification<WeatherRecord> dateTo(LocalDate to){
        return(root, query, cb) ->
        to ==null ? cb.conjunction() :cb.lessThanOrEqualTo(root.get("date") , to);
    }
    public static Specification<WeatherRecord> hasCondition(WeatherConditions conditions){
        return  (root, query, cb) ->
                conditions == null ? cb.conjunction() : cb.equal(root.get("condition"),conditions);
    }
    public static Specification<WeatherRecord> minTemp(Double min){
        return (root, query, cb) ->
                min == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("temperature"),min);
    }
    public static Specification<WeatherRecord> maxTemp(Double max){
        return (root, query, cb) ->
                max == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.get("temperature"),max);
    }

}
