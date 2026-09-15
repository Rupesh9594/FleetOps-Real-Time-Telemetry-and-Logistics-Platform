package com.fleetops.simulation.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "telemetry")
@Getter
@Setter
public class Telemetry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double latitude;

    private Double longitude;

    private Double speed;

    private Double rpm;

    private Double engineTemperature;

    private Double fuelLevel;

    private Double tirePressure;

    private LocalDateTime timestamp;

    @ManyToOne
    @JoinColumn(name = "truck_id", nullable = false)
    private Truck truck;
}