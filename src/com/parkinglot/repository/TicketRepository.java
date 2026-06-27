package com.parkinglot.repository;

import com.parkinglot.model.Ticket;
import java.util.*;

public class TicketRepository {

    private final Map<String, Ticket> tickets = new HashMap<>();

    public void save(Ticket ticket){
        tickets.put(ticket.getTicketId(), ticket);
    }

    public Ticket findById(String id){
        return tickets.get(id);
    }
}
