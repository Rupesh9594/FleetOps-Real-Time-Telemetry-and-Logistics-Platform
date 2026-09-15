package com.fleetops.simulation.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TruckResponse {

    private Long id;

    private String truckId;

    private String driverName;

    private String vehicleNumber;

    private String status;

    private LocalDateTime createdAt;
}