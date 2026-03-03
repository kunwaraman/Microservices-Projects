package com.ride.ride_service.Entity;


import com.ride.ride_service.Enum.RideStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Table(name="rides")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ride {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String rideId;   // public id uuid
    private String userId;
    private String pickUpLocation;
    private String dropLocation;
    @Enumerated(EnumType.STRING)
    private RideStatus rideStatus;
    private LocalDateTime createdAt;

}
