package com.parkinglot.strategy;

import com.parkinglot.enums.VehicleType;
import com.parkinglot.model.Ticket;

import java.time.Duration;
import java.time.LocalDateTime;

public class HourlyFeeStrategy implements FeeStrategy {

    @Override
    public double calculateFee(Ticket ticket) {

        LocalDateTime exit = ticket.getExitTime() == null
                ? LocalDateTime.now()
                : ticket.getExitTime();

        long hours = Math.max(1,
                Duration.between(ticket.getEntryTime(), exit).toHours());

        VehicleType type = ticket.getVehicle().getVehicleType();

        switch (type) {
            case BIKE: return hours * 20;
            case CAR:  return hours * 50;
            case BUS:  return hours * 100;
            default:   return 0;
        }
    }
}
