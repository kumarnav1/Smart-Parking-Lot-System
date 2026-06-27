package com.parkinglot.gate;

import com.parkinglot.manager.ParkingSpotManager;
import com.parkinglot.model.*;
import com.parkinglot.repository.TicketRepository;
import com.parkinglot.strategy.*;
import com.parkinglot.util.IdGenerator;

public class EntryGate {

    private final ParkingSpotManager manager;
    private final FeeStrategy feeStrategy;
    private final TicketRepository ticketRepository = new TicketRepository();

    public EntryGate(ParkingLot parkingLot,
                     ParkingStrategy parkingStrategy,
                     FeeStrategy feeStrategy){
        this.manager = new ParkingSpotManager(parkingLot, parkingStrategy);
        this.feeStrategy = feeStrategy;
    }

    public Ticket checkIn(Vehicle vehicle){

        ParkingSpot spot = manager.allocateSpot(vehicle);

        Ticket ticket = new Ticket(
                IdGenerator.generateTicketId(),
                vehicle,
                spot);

        ticketRepository.save(ticket);

        System.out.println("Allocated Spot : " + spot.getId());

        return ticket;
    }

    public FeeStrategy getFeeStrategy(){
        return feeStrategy;
    }
}
