package com.fleetops.simulation.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TelemetryRequest {

    @NotNull(message = "Truck ID is required")
    private Long truckId;

    @NotNull(message = "Latitude is required")
    private Double latitude;

    @NotNull(message = "Longitude is required")
    private Double longitude;

    @NotNull(message = "Speed is required")
    private Double speed;

    @NotNull(message = "RPM is required")
    private Double rpm;

    @NotNull(message = "Engine temperature is required")
    private Double engineTemperature;

    @NotNull(message = "Fuel level is required")
    private Double fuelLevel;

    @NotNull(message = "Tire pressure is required")
    private Double tirePressure;
}