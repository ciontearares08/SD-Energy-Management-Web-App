package com.services;

import com.dtos.DeviceDetailsDTO;
import com.dtos.SyncEvent;
import com.dtos.builders.DeviceBuilder;
import com.entities.Device;
import com.rabbitmq.SyncProducer;
import com.repositories.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DeviceService {

    private final DeviceRepository repository;
    private final SyncProducer syncProducer;

    public DeviceService(DeviceRepository repository,
                         SyncProducer syncProducer) {
        this.repository = repository;
        this.syncProducer = syncProducer;
    }

    public List<DeviceDetailsDTO> findAllDeviceDetails() {
        return repository.findAll()
                .stream()
                .map(DeviceBuilder::toDeviceDetailsDTO)
                .collect(Collectors.toList());
    }

    public DeviceDetailsDTO findDeviceById(UUID id) {
        Device device = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found"));
        return DeviceBuilder.toDeviceDetailsDTO(device);
    }

    public UUID insert(DeviceDetailsDTO dto) {
        Device entity = DeviceBuilder.toEntity(dto);
        entity.setId(null); // generate UUID
        Device saved = repository.save(entity);

        SyncEvent event = new SyncEvent();
        event.setEventType("DEVICE_CREATED");
        event.setDeviceId(saved.getId());
        event.setDeviceName(saved.getName());
        event.setMaxHourlyConsumption(saved.getMaxHourlyConsumption());

        syncProducer.send(event);

        return saved.getId();
    }

    public DeviceDetailsDTO update(UUID id, DeviceDetailsDTO dto) {
        Device device = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Device not found"));

        device.setName(dto.getName());
        device.setDescription(dto.getDescription());
        device.setMaxHourlyConsumption(dto.getMaxHourlyConsumption());
        device.setUserId(dto.getUserId());

        return DeviceBuilder.toDeviceDetailsDTO(repository.save(device));
    }

    public void delete(UUID id) {
        repository.deleteById(id);
    }

    public void assignDeviceToUser(UUID deviceId, UUID userId) {
        Device device = repository.findById(deviceId)
                .orElseThrow(() -> new RuntimeException("Device not found"));

        device.setUserId(userId);
        repository.save(device);
    }

    public List<DeviceDetailsDTO> getDevicesByUser(UUID userId) {
        return repository.findByUserId(userId)
                .stream()
                .map(DeviceBuilder::toDeviceDetailsDTO)
                .collect(Collectors.toList());
    }
}
