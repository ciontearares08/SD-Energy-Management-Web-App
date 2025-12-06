package com.dtos;// package com.dtos;

import java.util.UUID;

public class SyncEvent {

    // ex: "USER_CREATED", "DEVICE_CREATED"
    private String eventType;

    // pentru device events
    private UUID deviceId;
    private String deviceName;
    private Double maxHourlyConsumption;

    // pentru user events
    private UUID userId;
    private String username;   // opțional, dar util

    public SyncEvent() {}

    public String getEventType() {
        return eventType;
    }
    public void setEventType(String eventType) {
        this.eventType = eventType;
    }

    public UUID getDeviceId() {
        return deviceId;
    }
    public void setDeviceId(UUID deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }
    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public Double getMaxHourlyConsumption() {
        return maxHourlyConsumption;
    }
    public void setMaxHourlyConsumption(Double maxHourlyConsumption) {
        this.maxHourlyConsumption = maxHourlyConsumption;
    }

    public UUID getUserId() {
        return userId;
    }
    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
}
