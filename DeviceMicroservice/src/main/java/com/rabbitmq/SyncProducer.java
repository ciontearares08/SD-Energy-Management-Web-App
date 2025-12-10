package com.rabbitmq;// package com.rabbitmq;

import com.dtos.SyncEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SyncProducer {

    private final RabbitTemplate rabbitTemplate;
    private final String syncQueueName;

    public SyncProducer(RabbitTemplate rabbitTemplate,
                        @Value("${app.sync.queue}") String syncQueueName) {
        this.rabbitTemplate = rabbitTemplate;
        this.syncQueueName = syncQueueName;
    }

    public void send(SyncEvent event) {
        rabbitTemplate.convertAndSend(syncQueueName, event);
    }
}
