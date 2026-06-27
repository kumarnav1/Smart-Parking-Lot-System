package com.parkinglot.model;
import com.parkinglot.enums.SpotType;

public class BikeSpot extends ParkingSpot {
    public BikeSpot(int id){ super(id, SpotType.BIKE); }
}
