package com.fleetops.simulation.websocket;

import com.fleetops.simulation.simulator.TelemetrySimulator;
import com.fleetops.simulation.simulator.TruckSimulationState;
import com.fleetops.simulation.dto.response.TelemetryStreamResponse;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class TelemetryWebSocketService {

    private final SimpMessagingTemplate messagingTemplate;

    private final TelemetrySimulator telemetrySimulator;

    public TelemetryWebSocketService(
            SimpMessagingTemplate messagingTemplate,
            TelemetrySimulator telemetrySimulator) {

        this.messagingTemplate =
                messagingTemplate;

        this.telemetrySimulator =
                telemetrySimulator;
    }

    @Scheduled(fixedRate = 1000)
    public void sendTelemetry() {
        TruckSimulationState truck =
                telemetrySimulator.getTruckState(1L);

        TelemetryStreamResponse response =
                new TelemetryStreamResponse(
                        truck.getTruckId(),
                        truck.getSpeed(),
                        truck.getRpm(),
                        truck.getEngineTemperature(),
                        truck.getFuelLevel(),
                        truck.getTirePressure(),
                        truck.getLatitude(),
                        truck.getLongitude(),
                        truck.getStatus()
                );

        messagingTemplate.convertAndSend(
                "/topic/telemetry",
                response
        );
    }
}