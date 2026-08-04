package com.peruch.consumer_service.rabbitmq.consumer;

import lombok.extern.log4j.Log4j2;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Log4j2
@Component
public class Consumer {

    @RabbitListener(queues = "product.log")
    public void consumer(String message){
        log.info("Message received: {}", message);
    }
}
