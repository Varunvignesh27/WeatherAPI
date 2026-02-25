package com.example.demo.service;

import com.example.demo.entity.WeatherData;
import com.example.demo.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository repository;

    public List<WeatherData> getByMonth(int year, int month) {

        LocalDateTime start =
                LocalDate.of(year, month, 1).atStartOfDay();

        LocalDateTime end =
                start.plusMonths(1);

        return repository.findByDateTimeBetween(start, end);
    }

    public Map<Integer, Map<String, Double>> getMonthlyStats(int year) {

        LocalDateTime start =
                LocalDate.of(year, 1, 1).atStartOfDay();

        LocalDateTime end =
                start.plusYears(1);

        List<WeatherData> data =
                repository.findByDateTimeBetween(start, end);

        return data.stream()
                .filter(w -> w.getTemperature() != null)
                .collect(Collectors.groupingBy(
                        w -> w.getDateTime().getMonthValue(),
                        Collectors.collectingAndThen(
                                Collectors.mapping(
                                        WeatherData::getTemperature,
                                        Collectors.toList()),
                                temps -> {

                                    Collections.sort(temps);

                                    double min = temps.get(0);
                                    double max = temps.get(temps.size()-1);
                                    double median =
                                            temps.get(temps.size()/2);

                                    return Map.of(
                                            "min", min,
                                            "max", max,
                                            "median", median
                                    );
                                }
                        )
                ));
    }
}
