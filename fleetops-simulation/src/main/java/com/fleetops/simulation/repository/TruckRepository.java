package com.fleetops.simulation.repository;

import com.fleetops.simulation.entity.Truck;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TruckRepository extends JpaRepository<Truck, Long> {

    Optional<Truck> findByTruckId(String truckId);

    Optional<Truck> findByVehicleNumber(String vehicleNumber);

}