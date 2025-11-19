package com.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class DeviceDetailsDTO {

    private UUID id;

    @NotBlank(message = "Device name is required")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    @NotNull(message = "Max consumption is required")
    private Double maxHourlyConsumption;

    private UUID userId; // <-- FIXED name

    public DeviceDetailsDTO() {}

    public DeviceDetailsDTO(UUID id, String name, String description, Double maxHourlyConsumption, UUID userId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.maxHourlyConsumption = maxHourlyConsumption;
        this.userId = userId;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getMaxHourlyConsumption() { return maxHourlyConsumption; }
    public void setMaxHourlyConsumption(Double maxHourlyConsumption) { this.maxHourlyConsumption = maxHourlyConsumption; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
}
