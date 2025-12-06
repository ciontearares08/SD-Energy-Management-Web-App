package com.rabbitmq;

import com.dtos.SyncEvent;
import com.entities.DeviceShadow;
import com.repositories.DeviceShadowRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class SyncListener {

    private final DeviceShadowRepository deviceShadowRepository;

    public SyncListener(DeviceShadowRepository deviceShadowRepository) {
        this.deviceShadowRepository = deviceShadowRepository;
    }

    @RabbitListener(queues = "${app.sync.queue}")
    @Transactional
    public void onSyncEvent(SyncEvent event) {
        if (!"DEVICE_CREATED".equals(event.getEventType())) {
            return; // ignorăm alte tipuri (ex. USER_CREATED, dacă le adaugi mai târziu)
        }

        if (deviceShadowRepository.existsById(event.getDeviceId())) {
            // deja există -> poți face update dacă vrei
            return;
        }

        DeviceShadow d = new DeviceShadow();
        d.setId(event.getDeviceId());
        d.setName(event.getDeviceName());
        d.setMaxHourlyConsumption(event.getMaxHourlyConsumption());

        deviceShadowRepository.save(d);

        System.out.println("SYNC: device " + event.getDeviceId() + " salvat în monitoring-service");
    }
}
