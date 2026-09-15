package com.fleetops.simulation.controller;

import com.fleetops.simulation.dto.request.TruckRequest;
import com.fleetops.simulation.dto.response.TruckResponse;
import com.fleetops.simulation.service.TruckService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RestController
@RequestMapping("/api/trucks")
@Tag(
        name = "Truck Management",
        description = "APIs for registering and managing FleetOps trucks"
)
public class TruckController {

    private final TruckService truckService;

    public TruckController(TruckService truckService) {
        this.truckService = truckService;
    }

    @GetMapping("/test")
    public String test() {
        return "JWT Working";
    }

    @Operation(
            summary = "Register a new truck",
            description = "Creates and stores a new truck in the FleetOps system"
    )
    @PostMapping
    public ResponseEntity<TruckResponse> createTruck(
            @Valid @RequestBody TruckRequest request) {

        TruckResponse response =
                truckService.createTruck(request);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Get all trucks",
            description = "Retrieves all registered trucks from the FleetOps system"
    )
    @GetMapping
    public ResponseEntity<List<TruckResponse>> getAllTrucks() {

        return ResponseEntity.ok(
                truckService.getAllTrucks()
        );
    }

    @Operation(
            summary = "Get truck by ID",
            description = "Retrieves a specific truck using its database ID"
    )
    @GetMapping("/{id}")
    public ResponseEntity<TruckResponse> getTruckById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                truckService.getTruckById(id)
        );
    }

    @Operation(
            summary = "Update truck",
            description = "Updates an existing truck"
    )
    @PutMapping("/{id}")
    public ResponseEntity<TruckResponse> updateTruck(
            @PathVariable Long id,
            @Valid @RequestBody TruckRequest request) {

        return ResponseEntity.ok(
                truckService.updateTruck(id, request)
        );
    }

    @Operation(
            summary = "Delete truck",
            description = "Deletes a truck by database ID"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTruck(
            @PathVariable Long id) {

        truckService.deleteTruck(id);

        return ResponseEntity.ok(
                "Truck deleted successfully"
        );
    }
}