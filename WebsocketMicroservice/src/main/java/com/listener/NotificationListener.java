package com.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    // Asigură-te că această coadă ("energy-overconsumption") este creată în RabbitMQ
    // și că Monitoring Service din A2 trimite mesaje aici.
    @RabbitListener(queues = "energy-overconsumption")
    public void handleOverconsumption(String alertJson) {
        System.out.println("ALERT RECEIVED FROM RABBITMQ: " + alertJson);

        // Trimitem alerta instant către Frontend via WebSocket
        messagingTemplate.convertAndSend("/topic/alerts", alertJson);
    }
}