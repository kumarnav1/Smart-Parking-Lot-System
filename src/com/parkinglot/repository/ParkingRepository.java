package com.parkinglot.repository;

import com.parkinglot.model.ParkingLot;

public class ParkingRepository {

    private final ParkingLot parkingLot;

    public ParkingRepository(ParkingLot parkingLot){
        this.parkingLot = parkingLot;
    }

    public ParkingLot getParkingLot(){
        return parkingLot;
    }
}
