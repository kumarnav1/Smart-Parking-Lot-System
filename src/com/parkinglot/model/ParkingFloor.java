package com.parkinglot.model;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNo;
    private final List<ParkingSpot> parkingSpots=new ArrayList<>();

    public ParkingFloor(int floorNo){ this.floorNo=floorNo; }

    public void addSpot(ParkingSpot spot){ parkingSpots.add(spot); }

    public List<ParkingSpot> getParkingSpots(){ return parkingSpots; }

    public int getFloorNo(){ return floorNo; }
}
