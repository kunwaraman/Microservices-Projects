package com.ride.ride_service.request;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RideRequestEvent {
    private String rideId;
    private String userId;
    private String pickUpLocation;
    private String dropLocation;

}
