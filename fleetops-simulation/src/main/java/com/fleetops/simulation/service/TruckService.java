package com.fleetops.simulation.service;

import com.fleetops.simulation.dto.request.TruckRequest;
import com.fleetops.simulation.dto.response.TruckResponse;
import com.fleetops.simulation.entity.Truck;
import com.fleetops.simulation.exception.TruckNotFoundException;
import com.fleetops.simulation.repository.TruckRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class TruckService {

    private static final Logger logger =
            LoggerFactory.getLogger(TruckService.class);

    private final TruckRepository truckRepository;
    private final AuditLogService auditLogService;

    public TruckService(
            TruckRepository truckRepository,
            AuditLogService auditLogService) {

        this.truckRepository = truckRepository;
        this.auditLogService = auditLogService;
    }

    public TruckResponse createTruck(TruckRequest request) {

        logger.info(
                "Creating truck with truckId: {}",
                request.getTruckId()
        );

        Truck truck = new Truck();

        truck.setTruckId(request.getTruckId());
        truck.setDriverName(request.getDriverName());
        truck.setVehicleNumber(request.getVehicleNumber());
        truck.setStatus("ACTIVE");
        truck.setCreatedAt(LocalDateTime.now());

        Truck savedTruck = truckRepository.save(truck);

        auditLogService.logAction(
                "SYSTEM",
                "CREATED_TRUCK_" + savedTruck.getTruckId()
        );

        logger.info(
                "Truck created successfully with database id: {}",
                savedTruck.getId()
        );

        return convertToResponse(savedTruck);
    }

    public List<TruckResponse> getAllTrucks() {

        logger.info("Fetching all trucks");

        auditLogService.logAction(
                "SYSTEM",
                "VIEWED_ALL_TRUCKS"
        );

        return truckRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public TruckResponse getTruckById(Long id) {

        logger.info("Fetching truck with id: {}", id);

        Truck truck = truckRepository.findById(id)
                .orElseThrow(() ->
                        new TruckNotFoundException(
                                "Truck not found with id: " + id
                        ));

        auditLogService.logAction(
                "SYSTEM",
                "VIEWED_TRUCK_" + truck.getTruckId()
        );

        logger.info(
                "Truck found successfully with id: {}",
                id
        );

        return convertToResponse(truck);
    }

    public TruckResponse updateTruck(
            Long id,
            TruckRequest request) {

        logger.info(
                "Updating truck with id: {}",
                id
        );

        Truck truck = truckRepository.findById(id)
                .orElseThrow(() ->
                        new TruckNotFoundException(
                                "Truck not found with id: " + id
                        ));

        truck.setDriverName(
                request.getDriverName()
        );

        truck.setVehicleNumber(
                request.getVehicleNumber()
        );

        Truck updatedTruck =
                truckRepository.save(truck);

        auditLogService.logAction(
                "SYSTEM",
                "UPDATED_TRUCK_" +
                        updatedTruck.getTruckId()
        );

        logger.info(
                "Truck updated successfully with id: {}",
                updatedTruck.getId()
        );

        return convertToResponse(updatedTruck);
    }

    public void deleteTruck(Long id) {

        logger.info(
                "Deleting truck with id: {}",
                id
        );

        Truck truck = truckRepository.findById(id)
                .orElseThrow(() ->
                        new TruckNotFoundException(
                                "Truck not found with id: " + id
                        ));

        auditLogService.logAction(
                "SYSTEM",
                "DELETED_TRUCK_" +
                        truck.getTruckId()
        );

        truckRepository.delete(truck);

        logger.info(
                "Truck deleted successfully with id: {}",
                id
        );
    }

    private TruckResponse convertToResponse(Truck truck) {

        TruckResponse response = new TruckResponse();

        response.setId(truck.getId());
        response.setTruckId(truck.getTruckId());
        response.setDriverName(truck.getDriverName());
        response.setVehicleNumber(truck.getVehicleNumber());
        response.setStatus(truck.getStatus());
        response.setCreatedAt(truck.getCreatedAt());

        return response;
    }
}