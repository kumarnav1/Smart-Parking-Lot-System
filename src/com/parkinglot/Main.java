package com.parkinglot;

import com.parkinglot.gate.EntryGate;
import com.parkinglot.gate.ExitGate;
import com.parkinglot.model.*;
import com.parkinglot.strategy.HourlyFeeStrategy;
import com.parkinglot.strategy.NearestParkingStrategy;

public class Main {

    public static void main(String[] args) throws Exception {

        ParkingLot parkingLot = ParkingLot.getInstance();

        ParkingFloor floor1 = new ParkingFloor(1);

        floor1.addSpot(new BikeSpot(1));
        floor1.addSpot(new BikeSpot(2));

        floor1.addSpot(new CarSpot(3));
        floor1.addSpot(new CarSpot(4));
        floor1.addSpot(new CarSpot(5));

        floor1.addSpot(new BusSpot(6));

        parkingLot.addFloor(floor1);

        EntryGate entryGate = new EntryGate(
                parkingLot,
                new NearestParkingStrategy(),
                new HourlyFeeStrategy());

        ExitGate exitGate = new ExitGate(parkingLot);

        Vehicle car = new Car("KA01AB1234");

        System.out.println("===== CHECK IN =====");
        Ticket ticket = entryGate.checkIn(car);

        Thread.sleep(3000);

        System.out.println("===== CHECK OUT =====");
        exitGate.checkOut(ticket);

        System.out.println("Ticket Id : " + ticket.getTicketId());
        System.out.println("Amount Paid : " + ticket.getAmount());
        System.out.println("Status : " + ticket.getStatus());
    }
}
