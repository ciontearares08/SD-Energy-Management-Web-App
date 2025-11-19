package com.dtos;

import com.entities.User;

import java.util.Objects;
import java.util.UUID;

public class DeviceDTO {
    private User user;
    private String name;
    private Double maxHourlyConsumption;

    public DeviceDTO() {}
    public DeviceDTO(User user, String name, Double maxHourlyConsumption) {
        this.user = user;
        this.name = name;
        this.maxHourlyConsumption = maxHourlyConsumption;
    }

    // Getters and setters
    public User getId() { return user; }
    public void setId(User user) { this.user = user; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getMaxHourlyConsumption() { return maxHourlyConsumption; }
    public void setMaxHourlyConsumption(Double maxHourlyConsumption) { this.maxHourlyConsumption = maxHourlyConsumption; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DeviceDTO that = (DeviceDTO) o;
        return Objects.equals(name, that.name) &&
                Objects.equals(maxHourlyConsumption, that.maxHourlyConsumption);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, maxHourlyConsumption);
    }
}
