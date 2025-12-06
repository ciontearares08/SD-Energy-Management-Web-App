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
        // aici deja ai DTO-ul deserializat automat de Jackson2JsonMessageConverter
        monitoringService.processMeasurement(dto);
    }
}
