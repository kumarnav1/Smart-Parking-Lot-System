package com.parkinglot.gate;

import com.parkinglot.enums.TicketStatus;
import com.parkinglot.model.*;

import java.time.LocalDateTime;

public class ExitGate {

    private final ParkingLot parkingLot;

    public ExitGate(ParkingLot parkingLot){
        this.parkingLot = parkingLot;
    }

    public void checkOut(Ticket ticket){

        ticket.setExitTime(LocalDateTime.now());

        long hours = java.time.Duration
                .between(ticket.getEntryTime(), ticket.getExitTime())
                .toHours();

        double amount;

        switch(ticket.getVehicle().getVehicleType()){
            case BIKE: amount=Math.max(1,hours)*20; break;
            case CAR: amount=Math.max(1,hours)*50; break;
            default: amount=Math.max(1,hours)*100;
        }

        ticket.setAmount(amount);
        ticket.setStatus(TicketStatus.CLOSED);

        ticket.getParkingSpot().removeVehicle();

        System.out.println("Amount : "+amount);
        System.out.println("Vehicle Exited Successfully");
    }
}
