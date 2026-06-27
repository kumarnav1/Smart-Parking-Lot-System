package com.parkinglot.strategy;

import com.parkinglot.model.Ticket;

public interface FeeStrategy {
    double calculateFee(Ticket ticket);
}
