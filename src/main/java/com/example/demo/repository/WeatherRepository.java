package com.example.demo.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.demo.entity.WeatherData;

public interface WeatherRepository extends JpaRepository<WeatherData,Long>{
	
	List<WeatherData> findByDateTimeBetween(
            LocalDateTime start,
            LocalDateTime end);

}
