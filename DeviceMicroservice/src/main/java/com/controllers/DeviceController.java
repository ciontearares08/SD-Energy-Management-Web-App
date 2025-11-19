package com.controllers;

import com.dtos.DeviceDetailsDTO;
import com.services.DeviceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/devices")
@Validated
public class DeviceController {

    private final DeviceService service;

    public DeviceController(DeviceService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DeviceDetailsDTO>> getDevices() {
        return ResponseEntity.ok(service.findAllDeviceDetails());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DeviceDetailsDTO> getDevice(@PathVariable UUID id) {
        return ResponseEntity.ok(service.findDeviceById(id));
    }

    @PostMapping
    public ResponseEntity<Void> createDevice(@Valid @RequestBody DeviceDetailsDTO dto) {
        UUID id = service.insert(dto);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(id).toUri();
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<DeviceDetailsDTO> updateDevice(
            @PathVariable UUID id,
            @Valid @RequestBody DeviceDetailsDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable UUID id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{deviceId}/assign/{userId}")
    public ResponseEntity<Void> assign(@PathVariable UUID deviceId, @PathVariable UUID userId) {
        service.assignDeviceToUser(deviceId, userId);
        return ResponseEntity.noContent().build();
    }

    // 🔥 ADĂUGAT — endpoint pentru device-urile unui user
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<DeviceDetailsDTO>> getDevicesByUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(service.getDevicesByUser(userId));
    }
}
