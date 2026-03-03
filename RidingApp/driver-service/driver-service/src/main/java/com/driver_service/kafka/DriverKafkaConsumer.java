package com.driver_service.kafka;

import com.driver_service.entity.Driver;
import com.driver_service.event.RideCreatedEvent;
import com.driver_service.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DriverKafkaConsumer {

    private final DriverRepository driverRepository;


    @KafkaListener(topics = "ride-topic",groupId = "driver-group")
    public void consumeRide(RideCreatedEvent event){

        System.out.println("Received Ride" + event.getRideId());

        Optional<Driver> driverOpt =  driverRepository.findFirstByAvailableTrue();

        if(driverOpt.isPresent()){
            Driver driver = driverOpt.get();
            driver.setAvailable(false);
            driverRepository.save(driver);

            System.out.println("driver assigned:" + driver.getName());
        }else{
            System.out.println("Driver not available");
        }

    }

}
