package com.parkinglot.model;


import com.parkinglot.enums.VehicleType;

public class Bike extends Vehicle {

    public Bike(String vehicleNumber) {
        super(vehicleNumber, VehicleType.BIKE);
    }
}