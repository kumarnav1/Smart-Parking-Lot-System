package com.parkinglot.model;
import com.parkinglot.enums.SpotType;

public class CarSpot extends ParkingSpot {
    public CarSpot(int id){ super(id, SpotType.CAR); }
}
