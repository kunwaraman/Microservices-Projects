package com.notification_service.event;


import lombok.Data;

@Data
public class PaymentSuccessEvent {
    private String rideId;
    private Long driverId;
    private double amount;
}
