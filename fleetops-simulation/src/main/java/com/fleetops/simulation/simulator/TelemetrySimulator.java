package com.fleetops.simulation.simulator;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.Random;
import com.fleetops.simulation.service.simulation.TelemetryPersistenceService;

@Component
public class TelemetrySimulator {

    public TelemetrySimulator(
            TelemetryPersistenceService telemetryPersistenceService) {

        this.telemetryPersistenceService =
                telemetryPersistenceService;

        truckStates.put(
                1L,
                new TruckSimulationState(1L)
        );
    }

    private final Random random = new Random();
    private final TelemetryPersistenceService telemetryPersistenceService;
    private final Map<Long, TruckSimulationState> truckStates =
            new ConcurrentHashMap<>();
    public TruckSimulationState getTruckState(
            Long truckId) {

        return truckStates.computeIfAbsent(
                truckId,
                TruckSimulationState::new
        );
    }

    // ==========================================
    // NORMAL TELEMETRY VALUES
    // ==========================================



    // ==========================================
    // FAILURE DEGRADATION INTERVAL
    // ==========================================

    private static final long FAILURE_DEGRADATION_INTERVAL_SECONDS = 30;


    // ==========================================
    // REAL-TIME TELEMETRY GENERATION
    // ==========================================

    @Scheduled(fixedRate = 1000)
    public void generateTelemetry() {

        truckStates.values()
                .forEach(this::updateTruckTelemetry);
    }
    private void updateTruckTelemetry(
            TruckSimulationState truck) {

        if (truck.getStatus()
                != TruckSimulationStatus.STOPPED) {

            truck.setSpeed(
                    generateValue(
                            truck.getSpeed(),
                            2.0
                    )
            );

            truck.setRpm(
                    generateValue(
                            truck.getRpm(),
                            50.0
                    )
            );

            truck.setEngineTemperature(
                    generateValue(
                            truck.getEngineTemperature(),
                            1.0
                    )
            );

            truck.setFuelLevel(
                    decreaseFuel(
                            truck.getFuelLevel()
                    )
            );

            truck.setTirePressure(
                    generateValue(
                            truck.getTirePressure(),
                            0.5
                    )
            );
        }

        degradeActiveFailures(truck);

        updateTruckLocation(truck);
        updateTruckStatus(truck);
        printTruckTelemetry(truck);

        telemetryPersistenceService.saveTelemetry(
                truck.getTruckId(),
                truck
        );
    }



    private void updateTruckLocation(
            TruckSimulationState truck) {

        if (truck.getStatus()
                == TruckSimulationStatus.STOPPED) {

            return;
        }

        truck.setLatitude(
                truck.getLatitude()
                        + random.nextGaussian()
                        * 0.0001
        );

        truck.setLongitude(
                truck.getLongitude()
                        + random.nextGaussian()
                        * 0.0001
        );
    }
    private void printTruckTelemetry(
            TruckSimulationState truck) {

        System.out.println(
                "Truck "
                        + truck.getTruckId()
                        + " | Speed="
                        + String.format("%.2f",
                        truck.getSpeed())
                        + " | RPM="
                        + String.format("%.0f",
                        truck.getRpm())
                        + " | Temp="
                        + String.format("%.2f",
                        truck.getEngineTemperature())
                        + " | Fuel="
                        + String.format("%.2f",
                        truck.getFuelLevel())
                        + " | Tire="
                        + String.format("%.2f",
                        truck.getTirePressure())
                        + " | Status="
                        + truck.getStatus()
        );
    }
    // ==========================================
    // INJECT FAILURE
    // ==========================================
    public void injectFailure(
            Long truckId,
            FailureType failureType){

        TruckSimulationState truck =
                getTruckState(truckId);

        // Prevent duplicate failure
        if (truck.getActiveFailures().containsKey(failureType)) {

            System.out.println(
                    "⚠ Failure already active → "
                            + failureType
            );

            return;
        }


        // Get starting value
        double startingValue =
                getFailureStartingValue(
                        failureType
                );


        // Create independent failure state
        FailureState failureState =
                new FailureState(
                        failureType,
                        startingValue
                );


        // Store failure
        truck.getActiveFailures().put(
                failureType,
                failureState
        );


        // Immediately apply starting value
        applyFailureValue(
                truck,
                failureType,
                startingValue
        );


        // Recalculate truck status
        updateTruckStatus(truck);


        System.out.println(
                "⚠ FAILURE INJECTED → "
                        + failureType
                        + " | Starting Value: "
                        + String.format(
                        "%.2f",
                        startingValue
                )
        );
    }


    // ==========================================
    // RESET INDIVIDUAL FAILURE
    // ==========================================

    public void resetFailure(
            Long truckId,
            FailureType failureType) {

        TruckSimulationState truck =
                getTruckState(truckId);

        if (!truck.getActiveFailures()
                .containsKey(failureType)) {

            System.out.println(
                    "No active failure found → "
                            + failureType
            );

            return;
        }


        // Remove only selected failure
        truck.getActiveFailures()
                .remove(failureType);


        // Restore corresponding normal value
        restoreNormalValue(
                truck,
                failureType
        );


        // Recalculate truck status
        updateTruckStatus(truck);


        System.out.println(
                "✓ FAILURE RESET → "
                        + failureType
        );
    }


    // ==========================================
    // RESET ALL FAILURES
    // ==========================================

    public void resetAllFailures(
            Long truckId) {

        TruckSimulationState truck =
                getTruckState(truckId);

        truck.getActiveFailures().clear();

        truck.setSpeed(65.0);
        truck.setRpm(1800.0);
        truck.setEngineTemperature(80.0);
        truck.setFuelLevel(70.0);
        truck.setTirePressure(100.0);

        truck.setStatus(
                TruckSimulationStatus.RUNNING
        );
    }


    // ==========================================
    // FAILURE STARTING VALUES
    // ==========================================

    private double getFailureStartingValue(
            FailureType failureType) {

        return switch (failureType) {

            case TIRE_PRESSURE ->
                    90.0;

            case ENGINE_TEMPERATURE ->
                    90.0;

            case LOW_FUEL ->
                    10.0;

            case OVERSPEED ->
                    80.0;

            case HIGH_RPM ->
                    2500.0;
        };
    }


    // ==========================================
    // PROGRESSIVE FAILURE DEGRADATION
    // ==========================================

    private void degradeActiveFailures(
            TruckSimulationState truck) {

        if (truck.getActiveFailures().isEmpty()) {
            return;
        }

        LocalDateTime now =
                LocalDateTime.now();

        for (FailureState failureState :
                truck.getActiveFailures().values()) {

            long elapsedSeconds =
                    Duration.between(
                            failureState.getLastDegradationTime(),
                            now
                    ).getSeconds();

            if (elapsedSeconds <
                    FAILURE_DEGRADATION_INTERVAL_SECONDS) {

                continue;
            }

            FailureType failureType =
                    failureState.getFailureType();

            double currentValue =
                    failureState.getCurrentValue();

            double newValue =
                    currentValue;

            switch (failureType) {

                case TIRE_PRESSURE ->
                        newValue = currentValue - 5.0;

                case ENGINE_TEMPERATURE ->
                        newValue = currentValue + 5.0;

                case LOW_FUEL ->
                        newValue = currentValue - 1.0;

                case OVERSPEED ->
                        newValue = currentValue + 5.0;

                case HIGH_RPM ->
                        newValue = currentValue + 250.0;
            }

            failureState.setCurrentValue(
                    newValue
            );

            failureState.setLastDegradationTime(
                    now
            );

            applyFailureValue(
                    truck,
                    failureType,
                    newValue
            );

            updateFailureSeverity(
                    failureState
            );
        }
    }

    // ==========================================
    // APPLY FAILURE VALUE
    // ==========================================

    private void applyFailureValue(
            TruckSimulationState truck,
            FailureType failureType,
            double value) {

        switch (failureType) {

            case TIRE_PRESSURE ->
                    truck.setTirePressure(
                            Math.max(value, 0)
                    );

            case ENGINE_TEMPERATURE ->
                    truck.setEngineTemperature(
                            value
                    );

            case LOW_FUEL ->
                    truck.setFuelLevel(
                            Math.max(value, 0)
                    );

            case OVERSPEED ->
                    truck.setSpeed(
                            value
                    );

            case HIGH_RPM ->
                    truck.setRpm(
                            value
                    );
        }
    }


    // ==========================================
    // FAILURE SEVERITY
    // ==========================================

    private void updateFailureSeverity(
            FailureState failureState) {

        FailureType type =
                failureState.getFailureType();

        double value =
                failureState.getCurrentValue();


        FailureSeverity oldSeverity =
                failureState.getSeverity();


        FailureSeverity newSeverity =
                FailureSeverity.NORMAL;


        switch (type) {

            case TIRE_PRESSURE:

                if (value <= 30) {

                    newSeverity =
                            FailureSeverity.STOPPED;

                } else if (value < 50) {

                    newSeverity =
                            FailureSeverity.CRITICAL;

                } else {

                    newSeverity =
                            FailureSeverity.WARNING;
                }

                break;


            case ENGINE_TEMPERATURE:

                if (value >= 110) {

                    newSeverity =
                            FailureSeverity.STOPPED;

                } else if (value >= 105) {

                    newSeverity =
                            FailureSeverity.CRITICAL;

                } else {

                    newSeverity =
                            FailureSeverity.WARNING;
                }

                break;


            case LOW_FUEL:

                if (value <= 0) {

                    newSeverity =
                            FailureSeverity.STOPPED;

                } else if (value <= 5) {

                    newSeverity =
                            FailureSeverity.CRITICAL;

                } else {

                    newSeverity =
                            FailureSeverity.WARNING;
                }

                break;


            case OVERSPEED:

                if (value >= 120) {

                    newSeverity =
                            FailureSeverity.STOPPED;

                } else if (value >= 110) {

                    newSeverity =
                            FailureSeverity.CRITICAL;

                } else {

                    newSeverity =
                            FailureSeverity.WARNING;
                }

                break;


            case HIGH_RPM:

                if (value >= 4000) {

                    newSeverity =
                            FailureSeverity.STOPPED;

                } else if (value >= 3500) {

                    newSeverity =
                            FailureSeverity.CRITICAL;

                } else {

                    newSeverity =
                            FailureSeverity.WARNING;
                }

                break;
        }


        // Save severity
        failureState.setSeverity(
                newSeverity
        );


        // Log only when severity changes
        if (oldSeverity != newSeverity) {

            System.out.println(
                    "🚨 FAILURE STATE CHANGE → "
                            + type
                            + " : "
                            + oldSeverity
                            + " → "
                            + newSeverity
            );
        }
    }


    // ==========================================
    // UPDATE OVERALL TRUCK STATUS
    // ==========================================

    private void updateTruckStatus(
            TruckSimulationState truck) {

        TruckSimulationStatus newStatus =
                TruckSimulationStatus.RUNNING;

        for (FailureState failure :
                truck.getActiveFailures().values()) {

            FailureSeverity severity =
                    failure.getSeverity();

            if (severity ==
                    FailureSeverity.STOPPED) {

                newStatus =
                        TruckSimulationStatus.STOPPED;

                break;
            }

            if (severity ==
                    FailureSeverity.CRITICAL) {

                newStatus =
                        TruckSimulationStatus.CRITICAL;
            }

            else if (
                    severity ==
                            FailureSeverity.WARNING
                            &&
                            newStatus ==
                                    TruckSimulationStatus.RUNNING) {

                newStatus =
                        TruckSimulationStatus.WARNING;
            }
        }

        truck.setStatus(
                newStatus
        );

        if (newStatus ==
                TruckSimulationStatus.STOPPED) {

            truck.setSpeed(0.0);
        }
    }


    // ==========================================
    // RESTORE NORMAL VALUE
    // ==========================================

    private void restoreNormalValue(
            TruckSimulationState truck,
            FailureType failureType) {

        switch (failureType) {

            case TIRE_PRESSURE ->
                    truck.setTirePressure(100.0);

            case ENGINE_TEMPERATURE ->
                    truck.setEngineTemperature(80.0);

            case LOW_FUEL ->
                    truck.setFuelLevel(70.0);

            case OVERSPEED ->
                    truck.setSpeed(65.0);

            case HIGH_RPM ->
                    truck.setRpm(1800.0);
        }
    }


    // ==========================================
    // NORMAL GAUSSIAN SIMULATION
    // ==========================================

    private double generateValue(
            double currentValue,
            double variation) {

        double newValue =
                currentValue
                        + random.nextGaussian()
                        * variation;

        return Math.max(
                newValue,
                0
        );
    }


    // ==========================================
    // NORMAL FUEL CONSUMPTION
    // ==========================================

    private double decreaseFuel(
            double currentFuel) {

        double newFuel =
                currentFuel
                        - (
                        0.01
                                + random.nextDouble()
                                * 0.02
                );

        return Math.max(
                newFuel,
                0
        );
    }


    // ==========================================
    // PRINT TELEMETRY
    // ==========================================



    // ==========================================
    // GET ACTIVE FAILURES
    // ==========================================

    public Map<FailureType, FailureState>
    getActiveFailures(Long truckId) {

        return getTruckState(truckId)
                .getActiveFailures();
    }

    // ==========================================
    // GET TRUCK STATUS
    // ==========================================


    public TruckSimulationStatus
    getTruckStatus(Long truckId) {

        return getTruckState(truckId)
                .getStatus();
    }
}