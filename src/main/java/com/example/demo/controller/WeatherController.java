package com.example.demo.controller;

import com.example.demo.entity.WeatherData;
import com.example.demo.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService service;

    @GetMapping
    public List<WeatherData> getWeather(
            @RequestParam int year,
            @RequestParam int month) {

        return service.getByMonth(year, month);
    }

    @GetMapping("/stats")
    public Map<Integer, Map<String, Double>>
    getStats(@RequestParam int year) {

        return service.getMonthlyStats(year);
    }
}