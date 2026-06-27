package com.parkinglot.model;

import com.parkinglot.enums.TicketStatus;

import java.time.LocalDateTime;

public class Ticket {
    private String ticketId;
    private Vehicle vehicle;
    private ParkingSpot parkingSpot;
    private LocalDateTime entryTime;
    private LocalDateTime exitTime;
    private double amount;
    private TicketStatus status;

    public Ticket(String ticketId, Vehicle vehicle, ParkingSpot parkingSpot){
        this.ticketId=ticketId;
        this.vehicle=vehicle;
        this.parkingSpot=parkingSpot;
        this.entryTime=LocalDateTime.now();
        this.status=TicketStatus.ACTIVE;
    }

    public String getTicketId(){ return ticketId; }
    public Vehicle getVehicle(){ return vehicle; }
    public ParkingSpot getParkingSpot(){ return parkingSpot; }
    public LocalDateTime getEntryTime(){ return entryTime; }
    public LocalDateTime getExitTime(){ return exitTime; }
    public void setExitTime(LocalDateTime exitTime){ this.exitTime=exitTime; }
    public double getAmount(){ return amount; }
    public void setAmount(double amount){ this.amount=amount; }
    public TicketStatus getStatus(){ return status; }
    public void setStatus(TicketStatus status){ this.status=status; }
}
