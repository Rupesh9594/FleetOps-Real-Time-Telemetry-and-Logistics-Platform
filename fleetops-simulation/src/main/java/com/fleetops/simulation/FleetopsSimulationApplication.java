package com.fleetops.simulation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class FleetopsSimulationApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                FleetopsSimulationApplication.class,
                args
        );
    }
}