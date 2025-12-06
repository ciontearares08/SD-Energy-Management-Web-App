package com.controllers;

import com.dtos.HourlyConsumptionDTO;
import com.services.MonitoringService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/monitoring")
public class MonitoringController {

    private final MonitoringService service;

    public MonitoringController(MonitoringService service) {
        this.service = service;
    }

    // GET /monitoring/device/{deviceId}/day?date=2025-01-01
    @GetMapping("/device/{deviceId}/day")
    public ResponseEntity<List<HourlyConsumptionDTO>> getDailyConsumption(
            @PathVariable UUID deviceId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return ResponseEntity.ok(service.getDailyConsumption(deviceId, date));
    }
}
