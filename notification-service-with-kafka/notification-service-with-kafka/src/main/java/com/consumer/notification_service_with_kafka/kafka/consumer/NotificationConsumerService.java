package com.consumer.notification_service_with_kafka.kafka.consumer;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumerService {

    @KafkaListener(topics="order-data",groupId = "cg2")
    public void consume(String message){
        System.out.println("Received message :: " + message);

    }

}
