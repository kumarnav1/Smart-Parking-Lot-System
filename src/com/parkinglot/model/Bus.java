package com.parkinglot.model;

import com.parkinglot.enums.VehicleType;

public class Bus extends Vehicle {

    public Bus(String vehicleNumber) {
        super(vehicleNumber, VehicleType.BUS);
    }
}