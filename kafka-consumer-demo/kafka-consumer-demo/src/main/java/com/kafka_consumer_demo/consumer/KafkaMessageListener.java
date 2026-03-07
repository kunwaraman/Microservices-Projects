package com.kafka_consumer_demo.consumer;


import com.kafka_consumer_demo.dto.Customer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.TopicPartition;
import org.springframework.stereotype.Service;

@Service
public class KafkaMessageListener {

    Logger log = LoggerFactory.getLogger(KafkaMessageListener.class);


//    @KafkaListener(topics = "kafka-decide",groupId = "object-send")
//    public void consumeEvents(Customer customer){
//        log.info("consumer1 consume the message{}",customer.toString());
//    }

    @KafkaListener(topics = "kafka-decide",groupId = "object-send",
    topicPartitions = {@TopicPartition(topic = "kafka-decide",partitions = {"2"})})
    public void consumeEvents(String customer){
        log.info("consumer1 consume the message{}",customer.toString());
    }




/*
    @KafkaListener(topics = "kafka-demo3" ,groupId = "jt-group")
    public void consume1(String message){
        log.info("consumer1 consume the message {}" + message);

    }


    @KafkaListener(topics = "kafka-demo3" ,groupId = "jt-group")
    public void consume2(String message){
        log.info("consumer2 consume the message {}" + message);

    }

    @KafkaListener(topics = "kafka-demo3" ,groupId = "jt-group")
    public void consume3(String message){
        log.info("consumer3 consume the message {}" + message);

    }

    // 3 partiton hai to 3 consumer instance ko 5 partiton hai to 5 consumer instance ko

    // in real time you should not write multiple consumer instance

    @KafkaListener(topics = "kafka-demo3" ,groupId = "jt-group")
    public void consume4(String message){
        log.info("consumer4 consume the message {}" + message);

    }

     */


}
