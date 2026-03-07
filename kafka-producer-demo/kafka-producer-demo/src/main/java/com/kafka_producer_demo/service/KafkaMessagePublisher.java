package com.kafka_producer_demo.service;

import com.kafka_producer_demo.dto.Customer;
import org.springframework.kafka.support.SendResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaMessagePublisher {

    @Autowired
    private KafkaTemplate<String,Object> kafkaTemplate;

    public void sendMessageToTopic(String message){
        CompletableFuture<SendResult<String,Object>> future = kafkaTemplate.send("kafka-decide",3,null,message);
        future.whenComplete((result,ex)->{
            if(ex==null){
                System.out.println("Sent message=[" + message + "] with offset=[" + result.getRecordMetadata().offset() + "]");
            }else{
                System.out.println("unable to send message=[" + message +"] due to :" + ex.getMessage());
            }
        });

    }

    public void sendEventsToTopic(Customer customer) {
        try {


            CompletableFuture<SendResult<String, Object>> future = kafkaTemplate.send("kafka-d1", customer);
            future.whenComplete((result, ex) -> {
                if (ex == null) {
                    System.out.println("Sent message=[" + customer + "] with offset=[" + result.getRecordMetadata().offset() + "]");
                } else {
                    System.out.println("unable to send message=[" + customer + "] due to :" + ex.getMessage());
                }
            });
        } catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }

    }
}
