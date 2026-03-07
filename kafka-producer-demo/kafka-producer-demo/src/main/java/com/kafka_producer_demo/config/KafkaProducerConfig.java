package com.kafka_producer_demo.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaProducerConfig {

//    @Bean
//    public NewTopic createTopic(){   // we tell to spring what ever topic need we tell programmaticalyy
//        return new NewTopic("kafka-d1",5,(short) 1);
//    }
}
