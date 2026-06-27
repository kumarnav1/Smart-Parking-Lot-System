package com.parkinglot.model;

import com.parkinglot.enums.SpotType;

public abstract class ParkingSpot {
    private final int id;
    private final SpotType spotType;
    private boolean occupied;
    private Vehicle vehicle;

    public ParkingSpot(int id, SpotType spotType){
        this.id=id;
        this.spotType=spotType;
    }

    public boolean isAvailable(){ return !occupied; }

    public void parkVehicle(Vehicle vehicle){
        this.vehicle=vehicle;
        this.occupied=true;
    }

    public void removeVehicle(){
        this.vehicle=null;
        this.occupied=false;
    }

    public int getId(){ return id; }
    public SpotType getSpotType(){ return spotType; }
    public Vehicle getVehicle(){ return vehicle; }
}
