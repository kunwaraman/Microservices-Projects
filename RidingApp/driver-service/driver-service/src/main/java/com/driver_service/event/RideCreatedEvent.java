package com.driver_service.event;

import lombok.Data;

@Data
public class RideCreatedEvent {

    private String rideId;
    private String pickUpLocation;
    private String dropLocation;
    private String userId;


}
