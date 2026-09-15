package com.fleetops.simulation.exception;

public class TelemetryNotFoundException extends RuntimeException {

    public TelemetryNotFoundException(String message) {
        super(message);
    }
}