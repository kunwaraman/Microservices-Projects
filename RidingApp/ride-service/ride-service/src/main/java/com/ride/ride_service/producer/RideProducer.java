package com.ride.ride_service.producer;


import com.ride.ride_service.request.RideRequestEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RideProducer {

    private final KafkaTemplate<String, RideRequestEvent> kafkaTemplate;
    public void publishRideRequested(RideRequestEvent event){
        kafkaTemplate.send("ride-requested",event.getUserId(),event);
    }

}
