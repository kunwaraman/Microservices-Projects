package com.payment_service.kafkaconsumer;

import com.payment_service.entity.Payment;
import com.payment_service.event.DriverAssignedEvent;
import com.payment_service.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentKafkaCondumer {

    private final PaymentRepository paymentRepository;

    private final KafkaTemplate<String,Object> kafkaTemplate;

    @KafkaListener(topics = "driver-assigned-topic", groupId = "payment-group")
    public void consumerDriverAssigned(DriverAssignedEvent event){
        System.out.println("Received Driver Assigned Event for Ride: " + event.getRideId());

        Payment payment = new Payment();
        payment.setRideId(event.getRideId());
        payment.setDriverId(event.getDriverId());
        payment.setAmount(250.0);
        payment.setStatus("Success");
        paymentRepository.save(payment);
        kafkaTemplate.send("payment sucees topic",payment);
        System.out.println("Payment processed successfully for ride " + event.getRideId());
    }
}
