package com.parkinglot.manager;

import com.parkinglot.model.*;
import com.parkinglot.strategy.ParkingStrategy;

public class ParkingSpotManager {

    private final ParkingLot parkingLot;
    private final ParkingStrategy strategy;

    public ParkingSpotManager(ParkingLot parkingLot,
                              ParkingStrategy strategy) {
        this.parkingLot = parkingLot;
        this.strategy = strategy;
    }

    public synchronized ParkingSpot allocateSpot(Vehicle vehicle) {

        ParkingSpot spot = strategy.findSpot(parkingLot, vehicle);

        if (spot == null) {
            throw new RuntimeException("No parking spot available");
        }

        spot.parkVehicle(vehicle);

        return spot;
    }

    public synchronized void freeSpot(ParkingSpot spot) {
        spot.removeVehicle();
    }
}
