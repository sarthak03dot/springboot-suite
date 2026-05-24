package com.example.screen_test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.screen_test.entity.ForecastRecord;

public interface ForecastRepository extends JpaRepository<ForecastRecord, Long> {
    
}
