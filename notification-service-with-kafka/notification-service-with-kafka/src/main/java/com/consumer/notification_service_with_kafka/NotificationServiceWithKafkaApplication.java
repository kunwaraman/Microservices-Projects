package com.consumer.notification_service_with_kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class NotificationServiceWithKafkaApplication {
	public static void main(String[] args) {
		SpringApplication.run(NotificationServiceWithKafkaApplication.class, args);
	}
}
