package com.ride.ride_service.service;


import com.ride.ride_service.Entity.Ride;
import com.ride.ride_service.Enum.RideStatus;
import com.ride.ride_service.Repository.RideRepository;
import com.ride.ride_service.producer.RideProducer;
import com.ride.ride_service.request.RideRequestEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RideService {
    private final RideRepository rideRepository;
    private final RideProducer rideProducer;


    public String requestRide(String userId,String pickup,String drop){
        String ridePublicId= UUID.randomUUID().toString();

        Ride ride = Ride.builder().rideId(ridePublicId)
                .userId(userId).pickUpLocation(pickup)
                .dropLocation(drop)
                .rideStatus(RideStatus.REQUESTED)
                .createdAt(LocalDateTime.now())
                .build();
        rideRepository.save(ride);

        // publish event after use
        RideRequestEvent event = RideRequestEvent.builder()
                .rideId(ridePublicId)
                .userId(userId)
                .pickUpLocation(pickup)
                .dropLocation(drop)
                .build();
        rideProducer.publishRideRequested(event);
        return ridePublicId;

    }

}
