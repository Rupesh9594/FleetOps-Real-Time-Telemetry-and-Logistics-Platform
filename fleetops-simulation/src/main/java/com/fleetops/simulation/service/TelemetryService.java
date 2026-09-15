package com.fleetops.simulation.service;

import com.fleetops.simulation.dto.request.TelemetryRequest;
import com.fleetops.simulation.dto.response.TelemetryResponse;
import com.fleetops.simulation.entity.Telemetry;
import com.fleetops.simulation.entity.Truck;
import com.fleetops.simulation.exception.TruckNotFoundException;
import com.fleetops.simulation.repository.TelemetryRepository;
import com.fleetops.simulation.repository.TruckRepository;
import org.springframework.stereotype.Service;
import com.fleetops.simulation.exception.TelemetryNotFoundException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TelemetryService {

    private final TelemetryRepository telemetryRepository;
    private final TruckRepository truckRepository;

    public TelemetryService(
            TelemetryRepository telemetryRepository,
            TruckRepository truckRepository) {

        this.telemetryRepository = telemetryRepository;
        this.truckRepository = truckRepository;
    }

    public TelemetryResponse createTelemetry(TelemetryRequest request) {

        Truck truck = truckRepository.findById(request.getTruckId())
                .orElseThrow(() ->
                        new TruckNotFoundException(
                                "Truck not found with id: "
                                        + request.getTruckId()
                        ));

        Telemetry telemetry = new Telemetry();

        telemetry.setTruck(truck);
        telemetry.setLatitude(request.getLatitude());
        telemetry.setLongitude(request.getLongitude());
        telemetry.setSpeed(request.getSpeed());
        telemetry.setRpm(request.getRpm());
        telemetry.setEngineTemperature(request.getEngineTemperature());
        telemetry.setFuelLevel(request.getFuelLevel());
        telemetry.setTirePressure(request.getTirePressure());
        telemetry.setTimestamp(LocalDateTime.now());

        Telemetry savedTelemetry =
                telemetryRepository.save(telemetry);

        return convertToResponse(savedTelemetry);
    }

    public List<TelemetryResponse> getAllTelemetry() {

        return telemetryRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public TelemetryResponse getTelemetryById(Long id) {

        Telemetry telemetry = telemetryRepository.findById(id)
                .orElseThrow(() ->
                        new TelemetryNotFoundException(
                                "Telemetry not found with id: " + id
                        ));

        return convertToResponse(telemetry);
    }
    private TelemetryResponse convertToResponse(
            Telemetry telemetry) {

        TelemetryResponse response =
                new TelemetryResponse();

        response.setId(telemetry.getId());

        response.setTruckId(
                telemetry.getTruck().getId()
        );

        response.setLatitude(
                telemetry.getLatitude()
        );

        response.setLongitude(
                telemetry.getLongitude()
        );

        response.setSpeed(
                telemetry.getSpeed()
        );

        response.setRpm(
                telemetry.getRpm()
        );

        response.setEngineTemperature(
                telemetry.getEngineTemperature()
        );

        response.setFuelLevel(
                telemetry.getFuelLevel()
        );

        response.setTirePressure(
                telemetry.getTirePressure()
        );

        response.setStatus(
                telemetry.getTruck().getStatus()
        );

        response.setTimestamp(
                telemetry.getTimestamp()
        );

        return response;
    }
}