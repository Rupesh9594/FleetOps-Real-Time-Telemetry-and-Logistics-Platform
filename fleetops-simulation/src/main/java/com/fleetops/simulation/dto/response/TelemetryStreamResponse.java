package com.fleetops.simulation.dto.response;

import com.fleetops.simulation.simulator.TruckSimulationStatus;

public class TelemetryStreamResponse {

    private Long truckId;

    private double speed;
    private double rpm;
    private double engineTemperature;
    private double fuelLevel;
    private double tirePressure;

    private double latitude;
    private double longitude;

    private TruckSimulationStatus status;

    public TelemetryStreamResponse() {
    }

    public TelemetryStreamResponse(
            Long truckId,
            double speed,
            double rpm,
            double engineTemperature,
            double fuelLevel,
            double tirePressure,
            double latitude,
            double longitude,
            TruckSimulationStatus status) {

        this.truckId = truckId;
        this.speed = speed;
        this.rpm = rpm;
        this.engineTemperature = engineTemperature;
        this.fuelLevel = fuelLevel;
        this.tirePressure = tirePressure;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
    }

    public Long getTruckId() {
        return truckId;
    }

    public double getSpeed() {
        return speed;
    }

    public double getRpm() {
        return rpm;
    }

    public double getEngineTemperature() {
        return engineTemperature;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public double getTirePressure() {
        return tirePressure;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public TruckSimulationStatus getStatus() {
        return status;
    }
}