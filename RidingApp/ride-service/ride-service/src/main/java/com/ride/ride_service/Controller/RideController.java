package com.ride.ride_service.Controller;


import com.ride.ride_service.dto.RideRequestDto;
import com.ride.ride_service.service.RideService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/rides")
public class RideController {

    private final RideService rideService;

    @PostMapping("/request")
    public String requestRide(@RequestBody RideRequestDto rideRequestDto){
        return rideService.requestRide(
                rideRequestDto.getUserId()
                        ,rideRequestDto.getPickUpLocation(),
                rideRequestDto.getDropLocation());


    }

}
