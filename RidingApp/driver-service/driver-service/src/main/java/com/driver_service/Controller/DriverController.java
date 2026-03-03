package com.driver_service.Controller;


import com.driver_service.entity.Driver;
import com.driver_service.repository.DriverRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DriverController {

    private final DriverRepository driverRepository;

    @PostMapping
    public Driver addDriver(@RequestBody Driver driver){
        driver.setAvailable(true);
        return driverRepository.save(driver);
    }

}
