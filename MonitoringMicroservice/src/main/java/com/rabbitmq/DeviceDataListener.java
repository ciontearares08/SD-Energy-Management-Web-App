package com.rabbitmq;

import com.dtos.MeasurementDTO;
import com.services.MonitoringService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DeviceDataListener {

    private final MonitoringService monitoringService;

    public DeviceDataListener(MonitoringService monitoringService) {
        this.monitoringService = monitoringService;
    }

    @RabbitListener(queues = "${app.device.data.queue}")
    public void onMessage(MeasurementDTO dto) {
        System.out.println(
                "RECV measurement for device " + dto.getDeviceId() +
                        " at " + dto.getTimestamp() +
                        " value=" + dto.getMeasurementValue() + " kWh"
        );

        monitoringService.processMeasurement(dto);
    }
}
