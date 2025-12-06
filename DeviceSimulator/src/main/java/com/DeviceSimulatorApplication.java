package com;

import com.dtos.MeasurementDTO;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.Random;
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

    public DeviceSimulatorApplication(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public static void main(String[] args) {
        SpringApplication.run(DeviceSimulatorApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Starting device simulator for deviceId = " + deviceId);
        Random random = new Random();

        while (true) {
            double value = 0.1 + random.nextDouble() * 0.9; // 0.1 - 1.0 kWh
            MeasurementDTO dto = new MeasurementDTO(
                    deviceId,
                    LocalDateTime.now(),
                    value
            );

            rabbitTemplate.convertAndSend(queueName, dto);
            System.out.println("Sent measurement: " + dto.getTimestamp() + " -> " + dto.getMeasurementValue() + " kWh");

            Thread.sleep(intervalMs);
        }
    }
}
