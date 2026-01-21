package com.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Numele cozii trebuie să fie identic cu cel din NotificationListener și application.properties
    public static final String OVERCONSUMPTION_QUEUE = "energy-overconsumption";

    @Bean
    public Queue overconsumptionQueue() {
        // Creează coada dacă nu există.
        // true = durable (rezistă la restart RabbitMQ)
        return new Queue(OVERCONSUMPTION_QUEUE, true, false, false);
    }
}