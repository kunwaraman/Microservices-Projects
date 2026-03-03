package com.payment_service.event;


import lombok.Data;

@Data
public class DriverAssignedEvent {

    private String rideId;

    private Long driverId;
    private String drivername;
}
