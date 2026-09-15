package com.fleetops.simulation.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TruckRequest {

    @NotBlank(message = "Truck ID is required")
    private String truckId;

    @NotBlank(message = "Driver name is required")
    private String driverName;

    @NotBlank(message = "Vehicle number is required")
    private String vehicleNumber;
}