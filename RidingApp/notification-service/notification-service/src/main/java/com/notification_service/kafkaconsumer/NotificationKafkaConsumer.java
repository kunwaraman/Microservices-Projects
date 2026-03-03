package com.notification_service.kafkaconsumer;


import com.notification_service.entity.Notification;
import com.notification_service.event.PaymentSuccessEvent;
import com.notification_service.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationKafkaConsumer {

    private final NotificationRepository notificationRepository;

    @KafkaListener(topics = "payment-success-topic",groupId = "notification-group")
    public void consumePaymentSuccess(PaymentSuccessEvent event){
        System.out.println("Payment sucess Received for Ride"  + event.getRideId());
        Notification notification = new Notification();
        notification.setRideId(event.getRideId());
        notification.setMessage("your ride payment of r " + event.getAmount() + "was successfull");
        notificationRepository.save(notification);
        System.out.println("Notification saved suceesfully");

    }


}
