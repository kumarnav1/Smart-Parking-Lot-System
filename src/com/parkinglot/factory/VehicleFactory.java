package com.parkinglot.factory;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.model.*;

public class VehicleFactory {

    public static Vehicle createVehicle(VehicleType type,String number){
        switch(type){
            case BIKE: return new Bike(number);
            case CAR: return new Car(number);
            case BUS: return new Bus(number);
            default: throw new IllegalArgumentException("Unsupported vehicle");
        }
    }
}
