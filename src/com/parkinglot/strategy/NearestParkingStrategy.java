package com.parkinglot.strategy;

import com.parkinglot.enums.SpotType;
import com.parkinglot.model.*;

public class NearestParkingStrategy implements ParkingStrategy {

    @Override
    public ParkingSpot findSpot(ParkingLot parkingLot, Vehicle vehicle) {
        for (ParkingFloor floor : parkingLot.getFloors()) {
            for (ParkingSpot spot : floor.getParkingSpots()) {
                if (spot.isAvailable()
                        && spot.getSpotType().name().equals(vehicle.getVehicleType().name())) {
                    return spot;
                }
            }
        }
        return null;
    }
}
