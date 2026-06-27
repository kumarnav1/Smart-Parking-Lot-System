package com.parkinglot.model;
import com.parkinglot.enums.SpotType;

public class BusSpot extends ParkingSpot {
    public BusSpot(int id){ super(id, SpotType.BUS); }
}
