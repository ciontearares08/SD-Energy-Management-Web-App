package com;

import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@EnableRabbit
@SpringBootApplication
public class WebsocketMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebsocketMicroserviceApplication.class, args);
    }
}
