package com.repositories;

import com.entities.DeviceShadow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DeviceShadowRepository extends JpaRepository<DeviceShadow, UUID> {
}
