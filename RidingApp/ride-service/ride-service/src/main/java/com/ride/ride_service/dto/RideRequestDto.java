package com.ride.ride_service.dto;


import lombok.Data;

@Data
public class RideRequestDto {

    private String userId;
    private String pickUpLocation;
    private String dropLocation;

}
