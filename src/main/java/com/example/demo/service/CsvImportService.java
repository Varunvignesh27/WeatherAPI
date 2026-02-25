package com.example.demo.service;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.WeatherData;
import com.example.demo.repository.WeatherRepository;
import com.opencsv.CSVReader;

import jakarta.annotation.PostConstruct;

@Service
public class CsvImportService {

    @Autowired
    private WeatherRepository repository;

    @PostConstruct
    public void loadData() throws Exception {

        InputStream is = getClass()
                .getClassLoader()
                .getResourceAsStream("testset.csv");

        if (is == null) {
            throw new RuntimeException("CSV file not found!");
        }

        CSVReader reader = new CSVReader(new InputStreamReader(is));
        reader.readNext(); // skip header

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HH:mm");

        String[] line;

        while ((line = reader.readNext()) != null) {

            WeatherData data = new WeatherData();

            data.setDateTime(parseDate(line[0], formatter));

            // ✅ FIXED HERE
            data.setWeatherCondition(line[1]);

            data.setTemperature(parseDouble(line[11]));
            data.setHumidity(parseDouble(line[6]));
            data.setPressure(parseDouble(line[8]));
            data.setHeatIndex(parseDouble(line[5]));
            data.setWindSpeed(parseDouble(line[19]));
            data.setVisibility(parseDouble(line[14]));

            data.setRain(parseInt(line[9]));
            data.setSnow(parseInt(line[10]));

            repository.save(data);
        }

        reader.close();
        System.out.println("CSV Imported Successfully");
    }

    private LocalDateTime parseDate(String value, DateTimeFormatter formatter) {
        try {
            return LocalDateTime.parse(value.trim(), formatter);
        } catch (Exception e) {
            return null;
        }
    }

    private Double parseDouble(String value) {
        if (value == null ||
            value.trim().isEmpty() ||
            value.equals("-9999")) {
            return null;
        }

        try {
            return Double.parseDouble(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Integer parseInt(String value) {
        if (value == null ||
            value.trim().isEmpty() ||
            value.equals("-9999")) {
            return null;
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}