package com.fleetops.simulation.service.simulation;

import com.fleetops.simulation.entity.Telemetry;
import com.fleetops.simulation.entity.Truck;
import com.fleetops.simulation.repository.TelemetryRepository;
import com.fleetops.simulation.repository.TruckRepository;
import com.fleetops.simulation.simulator.TruckSimulationState;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TelemetryPersistenceService {

    private final TelemetryRepository telemetryRepository;
    private final TruckRepository truckRepository;

    public TelemetryPersistenceService(
            TelemetryRepository telemetryRepository,
            TruckRepository truckRepository) {

        this.telemetryRepository = telemetryRepository;
        this.truckRepository = truckRepository;
    }

    public void saveTelemetry(
            Long truckId,
            TruckSimulationState state) {

        Truck truck =
                truckRepository.findById(truckId)
                        .orElse(null);

        if (truck == null) {
            return;
        }

        truck.setStatus(
                state.getStatus().name()
        );

        Telemetry telemetry =
                new Telemetry();

        telemetry.setTruck(truck);

        telemetry.setLatitude(
                state.getLatitude()
        );

        telemetry.setLongitude(
                state.getLongitude()
        );

        telemetry.setSpeed(
                state.getSpeed()
        );

        telemetry.setRpm(
                state.getRpm()
        );

        telemetry.setEngineTemperature(
                state.getEngineTemperature()
        );

        telemetry.setFuelLevel(
                state.getFuelLevel()
        );

        telemetry.setTirePressure(
                state.getTirePressure()
        );

        telemetry.setTimestamp(
                LocalDateTime.now()
        );

        telemetryRepository.save(
                telemetry
        );

        truckRepository.save(
                truck
        );
    }
}