package com.fleetops.simulation.controller;

import com.fleetops.simulation.dto.common.ApiResponse;
import com.fleetops.simulation.simulator.FailureState;
import com.fleetops.simulation.simulator.FailureType;
import com.fleetops.simulation.simulator.TruckSimulationStatus;
import com.fleetops.simulation.service.FailureSimulationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/simulation/trucks")
@Tag(
        name = "Failure Simulation",
        description = "APIs for injecting, monitoring and resetting simulated truck failures"
)
public class FailureController {

    private final FailureSimulationService failureSimulationService;

    public FailureController(
            FailureSimulationService failureSimulationService) {

        this.failureSimulationService =
                failureSimulationService;
    }


    // ==========================================
    // INJECT FAILURE
    // ==========================================

    @Operation(
            summary = "Inject a failure",
            description = "Injects a selected failure into the truck simulation"
    )
    @PostMapping(
            "/{truckId}/failure/{failureType}"
    )
    public ResponseEntity<ApiResponse<String>> injectFailure(
            @PathVariable Long truckId,
            @PathVariable FailureType failureType) {

        failureSimulationService.injectFailure(
                truckId,
                failureType
        );

        ApiResponse<String> response =
                new ApiResponse<>(
                        true,
                        "Failure injected successfully: "
                                + failureType,
                        failureType.name()
                );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


    // ==========================================
    // RESET INDIVIDUAL FAILURE
    // ==========================================

    @Operation(
            summary = "Reset a specific failure",
            description = "Removes one active failure and restores its telemetry value"
    )
    @DeleteMapping("/{truckId}/failure/{failureType}")
    public ResponseEntity<ApiResponse<String>> resetFailure(
            @PathVariable Long truckId,
            @PathVariable FailureType failureType) {

        failureSimulationService.resetFailure(
                truckId,
                failureType
        );

        ApiResponse<String> response =
                new ApiResponse<>(
                        true,
                        "Failure reset successfully: "
                                + failureType,
                        failureType.name()
                );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


    // ==========================================
    // RESET ALL FAILURES
    // ==========================================

    @Operation(
            summary = "Reset all failures",
            description = "Removes all active failures and restores normal truck simulation"
    )
    @PostMapping("/{truckId}/failure/reset-all")
    public ResponseEntity<ApiResponse<String>> resetAllFailures(
            @PathVariable Long truckId) {

        failureSimulationService.resetAllFailures(
                truckId
        );

        ApiResponse<String> response =
                new ApiResponse<>(
                        true,
                        "All failures reset successfully",
                        null
                );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


    // ==========================================
    // GET ACTIVE FAILURES
    // ==========================================

    @Operation(
            summary = "Get active failures",
            description = "Returns all currently active failures and their states"
    )
    @GetMapping("/{truckId}/failure/active")
    public ResponseEntity<ApiResponse<Map<FailureType, FailureState>>>
    getActiveFailures(
            @PathVariable Long truckId) {

        Map<FailureType, FailureState> activeFailures =
                failureSimulationService
                        .getActiveFailures(truckId);

        ApiResponse<
                Map<FailureType, FailureState>
                > response =
                new ApiResponse<>(
                        true,
                        "Active failures retrieved successfully",
                        activeFailures
                );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }


    // ==========================================
    // GET TRUCK STATUS
    // ==========================================

    @Operation(
            summary = "Get truck simulation status",
            description = "Returns the overall status of the simulated truck"
    )
    @GetMapping("/{truckId}/status")
    public ResponseEntity<ApiResponse<TruckSimulationStatus>>
    getTruckStatus(
            @PathVariable Long truckId){
        TruckSimulationStatus status =
                failureSimulationService
                        .getTruckStatus(truckId);
        ApiResponse<
                TruckSimulationStatus
                > response =
                new ApiResponse<>(
                        true,
                        "Truck status retrieved successfully",
                        status
                );

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(response);
    }
}