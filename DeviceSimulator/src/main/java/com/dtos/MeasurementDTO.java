package com.dtos;

import java.time.LocalDateTime;
import java.util.UUID;

public class MeasurementDTO {

    private UUID deviceId;
    private LocalDateTime timestamp;
    private double measurementValue;

    public MeasurementDTO() {
    }

    public MeasurementDTO(UUID deviceId, LocalDateTime timestamp, double measurementValue) {
        this.deviceId = deviceId;
        this.timestamp = timestamp;
        this.measurementValue = measurementValue;
    }

    public UUID getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(UUID deviceId) {
        this.deviceId = deviceId;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public double getMeasurementValue() {
        return measurementValue;
    }

    public void setMeasurementValue(double measurementValue) {
        this.measurementValue = measurementValue;
    }
}
