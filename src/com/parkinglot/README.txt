# Smart Parking Lot - Low Level Design (LLD)

## Overview

This project is a **Java-based Low Level Design (LLD)** implementation of a Smart Parking Lot system.

The objective is to demonstrate Object-Oriented Design principles, SOLID principles, and commonly used Design Patterns rather than building a production-ready application.

The project is implemented using **Core Java** without Spring Boot so that the focus remains on the LLD concepts.

---

# Functional Requirements

The system supports:

* Vehicle Check-In
* Vehicle Check-Out
* Automatic Parking Spot Allocation
* Parking Fee Calculation
* Parking Spot Availability Management
* Multiple Vehicle Types
* Multiple Parking Spot Types
* Thread-safe Parking Spot Allocation

---

# Supported Vehicle Types

* Bike
* Car
* Bus

---

# Supported Parking Spot Types

* Bike Spot
* Car Spot
* Bus Spot

A vehicle can only occupy a compatible parking spot.

---

# Project Structure

```
src
└── com
    └── parkinglot
        ├── Main.java
        │
        ├── enums
        │   ├── VehicleType.java
        │   ├── SpotType.java
        │   └── TicketStatus.java
        │
        ├── model
        │   ├── Vehicle.java
        │   ├── Car.java
        │   ├── Bike.java
        │   ├── Bus.java
        │   ├── ParkingSpot.java
        │   ├── BikeSpot.java
        │   ├── CarSpot.java
        │   ├── BusSpot.java
        │   ├── ParkingFloor.java
        │   ├── ParkingLot.java
        │   └── Ticket.java
        │
        ├── manager
        │   └── ParkingSpotManager.java
        │
        ├── strategy
        │   ├── ParkingStrategy.java
        │   ├── NearestParkingStrategy.java
        │   ├── FeeStrategy.java
        │   └── HourlyFeeStrategy.java
        │
        ├── gate
        │   ├── EntryGate.java
        │   └── ExitGate.java
        │
        ├── repository
        │   ├── ParkingRepository.java
        │   └── TicketRepository.java
        │
        ├── factory
        │   └── VehicleFactory.java
        │
        └── util
            └── IdGenerator.java
```

---

# Class Responsibilities

## Vehicle

Represents a vehicle entering the parking lot.

### Child Classes

* Bike
* Car
* Bus

---

## ParkingSpot

Represents a parking space.

Responsibilities:

* Store spot type
* Maintain occupied status
* Park vehicle
* Remove vehicle

### Child Classes

* BikeSpot
* CarSpot
* BusSpot

---

## ParkingFloor

Represents one floor inside the parking lot.

Responsibilities:

* Maintain parking spots
* Add parking spots
* Return available spots

---

## ParkingLot

Singleton class representing the complete parking lot.

Responsibilities:

* Store all parking floors
* Add new floors
* Provide global parking access

---

## Ticket

Represents a parking ticket.

Stores:

* Ticket Id
* Vehicle
* Parking Spot
* Entry Time
* Exit Time
* Amount
* Status

---

## ParkingSpotManager

Responsible for parking spot management.

Responsibilities

* Allocate Parking Spot
* Free Parking Spot
* Use Parking Strategy

Thread-safe using synchronized methods.

---

## EntryGate

Responsible for vehicle entry.

Flow:

Vehicle

↓

ParkingSpotManager

↓

Allocate Spot

↓

Create Ticket

↓

Store Ticket

↓

Return Ticket

---

## ExitGate

Responsible for vehicle exit.

Flow:

Ticket

↓

Calculate Fee

↓

Free Spot

↓

Close Ticket

↓

Display Amount

---

## ParkingStrategy

Strategy Pattern implementation.

Allows different parking allocation algorithms.

Current implementation:

* NearestParkingStrategy

Can be extended to:

* Random Strategy
* Best Fit Strategy
* Least Occupied Floor Strategy

---

## FeeStrategy

Strategy Pattern implementation.

Allows different pricing algorithms.

Current implementation:

* HourlyFeeStrategy

Can be extended to:

* Weekend Pricing
* Festival Pricing
* Night Pricing
* Flat Pricing

---

## VehicleFactory

Factory Pattern implementation.

Creates vehicles based on VehicleType.

---

## TicketRepository

Stores parking tickets.

Current Implementation:

* HashMap

Production:

* Database

---

## ParkingRepository

Stores ParkingLot instance.

---

## IdGenerator

Generates Ticket IDs using UUID.

---

# Design Patterns Used

## Singleton Pattern

Used In:

* ParkingLot

Purpose:

Only one ParkingLot should exist.

---

## Factory Pattern

Used In:

* VehicleFactory

Purpose:

Encapsulates vehicle object creation.

---

## Strategy Pattern

Used In:

Parking Spot Allocation

Fee Calculation

Purpose:

Allows changing algorithms without modifying existing code.

---

## Repository Pattern

Used In:

* TicketRepository
* ParkingRepository

Purpose:

Abstract data storage.

---

# OOP Principles

The project demonstrates:

* Encapsulation
* Abstraction
* Inheritance
* Polymorphism

---

# SOLID Principles

### Single Responsibility Principle

Every class has one responsibility.

Example:

EntryGate only handles vehicle entry.

---

### Open Closed Principle

New Parking Strategies and Fee Strategies can be added without modifying existing classes.

---

### Liskov Substitution Principle

Car, Bike and Bus can be used wherever Vehicle is expected.

---

### Interface Segregation Principle

Separate interfaces:

* ParkingStrategy
* FeeStrategy

---

### Dependency Inversion Principle

ParkingSpotManager depends on ParkingStrategy abstraction.

---

# Parking Flow

Vehicle Arrives

↓

Entry Gate

↓

ParkingSpotManager

↓

ParkingStrategy

↓

Allocate Spot

↓

Create Ticket

↓

Vehicle Parked

---

Vehicle Leaves

↓

Exit Gate

↓

Ticket

↓

FeeStrategy

↓

Calculate Fee

↓

Free Parking Spot

↓

Close Ticket

↓

Exit

---

# Concurrency

Parking spot allocation is synchronized.

Purpose:

Prevent two vehicles from occupying the same parking spot simultaneously.

---

# Time Complexity

Parking Allocation

Current:

O(n)

where n = total parking spots

Can be optimized using:

PriorityQueue

or

Map<VehicleType, Queue<ParkingSpot>>

to achieve nearly O(log n) allocation.

---

# Future Enhancements

* Multiple Entry Gates
* Multiple Exit Gates
* Parking Reservation
* EV Charging Spots
* Payment Gateway Integration
* QR Code Ticket
* Digital Receipt
* Database Support
* REST APIs
* Spring Boot Integration
* Microservice Architecture
* Notification Service
* Admin Dashboard
* Analytics Dashboard

---

# How to Run

1. Clone or download the project.

2. Open the project in IntelliJ IDEA.

3. Ensure all source files are placed under the `src` folder.

4. Run:

```
Main.java
```

5. Observe:

* Parking Spot Allocation
* Ticket Creation
* Fee Calculation
* Vehicle Exit

---

# Sample Output

```
===== CHECK IN =====

Allocated Spot : 3

===== CHECK OUT =====

Amount : 50.0

Vehicle Exited Successfully

Ticket Id : 3d7b6b89-1b6d-4c9d-90f2-f8c6f8c77b54

Amount Paid : 50.0

Status : CLOSED
```

---

# Technologies Used

* Java 17 (or Java 8+)
* Core Java
* Collections Framework
* UUID
* Java Time API
* Object-Oriented Programming

---

# Author

Developed as a Low Level Design (LLD) exercise to demonstrate object-oriented design, design patterns, and clean architecture for a Smart Parking Lot system.
