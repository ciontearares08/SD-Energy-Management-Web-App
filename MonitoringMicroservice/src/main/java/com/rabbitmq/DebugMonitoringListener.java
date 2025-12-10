package com.rabbitmq;

import com.dtos.MeasurementDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class DebugMonitoringListener {

    @RabbitListener(queues = "${app.device.data.queue}")
    public void debug(MeasurementDTO dto) {
        System.out.println(
                "DEBUG MONITORING 2: " + dto.getDeviceId()
                        + " ts=" + dto.getTimestamp()
                        + " value=" + dto.getMeasurementValue()
        );
    }
}
