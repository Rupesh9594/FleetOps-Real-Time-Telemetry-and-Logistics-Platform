package com.fleetops.simulation.simulator;

import java.util.HashMap;
import java.util.Map;

public class TruckSimulationState {

    private Long truckId;

    private double speed;
    private double rpm;
    private double engineTemperature;
    private double fuelLevel;
    private double tirePressure;

    private double latitude;
    private double longitude;

    private TruckSimulationStatus status;

    private Map<FailureType, FailureState> activeFailures =
            new HashMap<>();

    public TruckSimulationState(Long truckId) {

        this.truckId = truckId;

        this.speed = 65.0;
        this.rpm = 1800.0;
        this.engineTemperature = 80.0;
        this.fuelLevel = 70.0;
        this.tirePressure = 100.0;

        this.latitude = 19.0760;
        this.longitude = 72.8777;

        this.status = TruckSimulationStatus.RUNNING;
    }

    public Long getTruckId() {
        return truckId;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getRpm() {
        return rpm;
    }

    public void setRpm(double rpm) {
        this.rpm = rpm;
    }

    public double getEngineTemperature() {
        return engineTemperature;
    }

    public void setEngineTemperature(double engineTemperature) {
        this.engineTemperature = engineTemperature;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    public double getTirePressure() {
        return tirePressure;
    }

    public void setTirePressure(double tirePressure) {
        this.tirePressure = tirePressure;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public TruckSimulationStatus getStatus() {
        return status;
    }

    public void setStatus(TruckSimulationStatus status) {
        this.status = status;
    }

    public Map<FailureType, FailureState> getActiveFailures() {
        return activeFailures;
    }
}