package com.ride.ride_service.Repository;

import com.ride.ride_service.Entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RideRepository extends JpaRepository<Ride,Long> {
    Optional<Ride> findByRideId(String rideId);

}
