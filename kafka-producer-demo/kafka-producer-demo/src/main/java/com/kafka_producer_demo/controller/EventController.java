package com.kafka_producer_demo.controller;


import com.kafka_producer_demo.dto.Customer;
import com.kafka_producer_demo.service.KafkaMessagePublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/producer-app")
public class EventController {

    @Autowired
    private KafkaMessagePublisher kafkaMessagePublisher;

    @GetMapping("/publish/{message}")
    public ResponseEntity<?> publshMessage(@PathVariable String message){
        kafkaMessagePublisher.sendMessageToTopic(message);
        try{
            for (int i=0;i<=100;i++){
                kafkaMessagePublisher.sendMessageToTopic(message + " " + i);
            }
            return ResponseEntity.ok("message published successfully");
        } catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        }

    }






}
