package com.dtos.builders;

import com.dtos.DeviceDetailsDTO;
import com.entities.Device;

public class DeviceBuilder {

    private DeviceBuilder() {}

    public static DeviceDetailsDTO toDeviceDetailsDTO(Device device) {
        return new DeviceDetailsDTO(
                device.getId(),
                device.getName(),
                device.getDescription(),
                device.getMaxHourlyConsumption(),
                device.getUserId()
        );
    }

    public static Device toEntity(DeviceDetailsDTO dto) {
        Device device = new Device();
        device.setId(dto.getId());
        device.setName(dto.getName());
        device.setDescription(dto.getDescription());
        device.setMaxHourlyConsumption(dto.getMaxHourlyConsumption());
        device.setUserId(dto.getUserId());
        return device;
    }
}
