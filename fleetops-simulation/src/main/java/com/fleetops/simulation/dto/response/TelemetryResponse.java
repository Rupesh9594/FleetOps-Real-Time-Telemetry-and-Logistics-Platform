package com.fleetops.simulation.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TelemetryResponse {

    private Long id;

    private Long truckId;

    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double rpm;

    private Double engineTemperature;

    private Double fuelLevel;

    private Double tirePressure;

    private String status;


    private LocalDateTime timestamp;
}