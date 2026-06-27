package com.parkinglot.util;

import java.util.UUID;

public class IdGenerator {
    public static String generateTicketId(){
        return UUID.randomUUID().toString();
    }
}
