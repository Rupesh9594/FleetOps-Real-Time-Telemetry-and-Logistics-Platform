package com.fleetops.simulation.simulator;

import java.time.LocalDateTime;

public class FailureState {

    private FailureType failureType;

    private FailureSeverity severity;

    private boolean active;

    private double currentValue;

    private LocalDateTime startTime;

    private LocalDateTime lastDegradationTime;


    // ==========================================
    // CONSTRUCTOR
    // ==========================================

    public FailureState(
            FailureType failureType,
            double currentValue) {

        this.failureType = failureType;

        this.currentValue = currentValue;

        this.severity = FailureSeverity.WARNING;

        this.active = true;

        this.startTime = LocalDateTime.now();

        // The degradation timer starts when
        // the failure is injected.
        this.lastDegradationTime = this.startTime;
    }


    // ==========================================
    // GET FAILURE TYPE
    // ==========================================

    public FailureType getFailureType() {

        return failureType;
    }


    // ==========================================
    // GET SEVERITY
    // ==========================================

    public FailureSeverity getSeverity() {

        return severity;
    }


    // ==========================================
    // SET SEVERITY
    // ==========================================

    public void setSeverity(
            FailureSeverity severity) {

        this.severity = severity;
    }


    // ==========================================
    // ACTIVE STATUS
    // ==========================================

    public boolean isActive() {

        return active;
    }


    public void setActive(
            boolean active) {

        this.active = active;
    }


    // ==========================================
    // CURRENT VALUE
    // ==========================================

    public double getCurrentValue() {

        return currentValue;
    }


    public void setCurrentValue(
            double currentValue) {

        this.currentValue = currentValue;
    }


    // ==========================================
    // START TIME
    // ==========================================

    public LocalDateTime getStartTime() {

        return startTime;
    }


    // ==========================================
    // LAST DEGRADATION TIME
    // ==========================================

    public LocalDateTime getLastDegradationTime() {

        return lastDegradationTime;
    }


    public void setLastDegradationTime(
            LocalDateTime lastDegradationTime) {

        this.lastDegradationTime =
                lastDegradationTime;
    }
}