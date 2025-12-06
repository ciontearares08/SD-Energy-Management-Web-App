package com.services;

import com.dtos.HourlyConsumptionDTO;
import com.dtos.MeasurementDTO;
import com.entities.HourlyConsumption;
import com.repositories.HourlyConsumptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class MonitoringService {

    private final HourlyConsumptionRepository repo;

    public MonitoringService(HourlyConsumptionRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public void processMeasurement(MeasurementDTO dto) {
        LocalDate date = dto.getTimestamp().toLocalDate();
        int hour = dto.getTimestamp().getHour();
        UUID deviceId = dto.getDeviceId();

        HourlyConsumption hc = repo
                .findByDeviceIdAndDateAndHour(deviceId, date, hour)
                .orElseGet(() -> {
                    HourlyConsumption x = new HourlyConsumption();
                    x.setDeviceId(deviceId);
                    x.setDate(date);
                    x.setHour(hour);
                    x.setEnergyKwh(0.0);
                    return x;
                });

        hc.setEnergyKwh(hc.getEnergyKwh() + dto.getMeasurementValue());
        repo.save(hc);
    }

    @Transactional(readOnly = true)
    public List<HourlyConsumptionDTO> getDailyConsumption(UUID deviceId, LocalDate date) {
        return repo.findByDeviceIdAndDateOrderByHour(deviceId, date)
                .stream()
                .map(HourlyConsumptionDTO::fromEntity)
                .toList();
    }
}
