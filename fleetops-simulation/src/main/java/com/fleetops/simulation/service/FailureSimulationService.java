package com.fleetops.simulation.service;

import com.fleetops.simulation.simulator.FailureState;
import com.fleetops.simulation.simulator.FailureType;
import com.fleetops.simulation.simulator.TelemetrySimulator;
import com.fleetops.simulation.simulator.TruckSimulationStatus;

import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class FailureSimulationService {

    private final TelemetrySimulator telemetrySimulator;

    public FailureSimulationService(
            TelemetrySimulator telemetrySimulator) {

        this.telemetrySimulator = telemetrySimulator;
    }

    public void injectFailure(
            Long truckId,
            FailureType failureType) {

        telemetrySimulator.injectFailure(
                truckId,
                failureType
        );
    }

    public void resetFailure(
            Long truckId,
            FailureType failureType) {

        telemetrySimulator.resetFailure(
                truckId,
                failureType
        );
    }

    public void resetAllFailures(
            Long truckId) {

        telemetrySimulator.resetAllFailures(
                truckId
        );
    }

    public Map<FailureType, FailureState>
    getActiveFailures(
            Long truckId) {

        return telemetrySimulator
                .getActiveFailures(truckId);
    }

    public TruckSimulationStatus
    getTruckStatus(
            Long truckId) {

        return telemetrySimulator
                .getTruckStatus(truckId);
    }
}