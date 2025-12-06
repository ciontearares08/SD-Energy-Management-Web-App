package com.rabbitmq;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${app.device.data.queue}")
    private String deviceDataQueueName;

    @Value("${app.sync.queue}")
    private String syncQueueName;

    @Bean
    public Queue deviceDataQueue() {
        return new Queue(deviceDataQueueName, true);
    }

    @Bean
    public Queue syncQueue() {
        return new Queue(syncQueueName, true);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
