package com;

import com.dtos.MeasurementDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.UUID;

@SpringBootApplication
public class DeviceSimulatorApplication implements CommandLineRunner {

    private final RabbitTemplate rabbitTemplate;

    @Value("${app.device.data.queue}")
    private String queueName;

    @Value("${sim.device-id}")
    private UUID deviceId;

    @Value("${sim.interval-ms}")
    private long intervalMs;

    // Citim valoarea fixă din properties (default 1.0 dacă lipsește)
    @Value("${sim.measurement-value:1.0}")
    private double fixedMeasurementValue;

    public DeviceSimulatorApplication(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public static void main(String[] args) {
        SpringApplication.run(DeviceSimulatorApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=========================================");
        System.out.println("DEVICE SIMULATOR STARTED");
        System.out.println("Device ID: " + deviceId);
        System.out.println("Sending value: " + fixedMeasurementValue + " kWh");
        System.out.println("Interval: " + intervalMs + " ms");
        System.out.println("Target Queue: " + queueName);
        System.out.println("=========================================");

        while (true) {
            // Creăm DTO-ul cu valoarea constantă
            MeasurementDTO dto = new MeasurementDTO(
                    deviceId,
                    LocalDateTime.now(),
                    fixedMeasurementValue
            );

            try {
                // Trimitem pe coadă
                rabbitTemplate.convertAndSend(queueName, dto);
                System.out.println("[>>] Sent measurement: " + dto.getTimestamp() + " -> Val: " + dto.getMeasurementValue());
            } catch (Exception e) {
                System.err.println("[!!] Error sending message: " + e.getMessage());
            }

            // Așteptăm intervalul definit
            Thread.sleep(intervalMs);
        }
    }
}