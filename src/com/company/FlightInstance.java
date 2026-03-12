package com.company;

public class FlightInstance {
    private String departureTime;
    private String gate;
    private FlightStatus status;
    private Aircraft aircraft; // This links the instance to a specific plane

    public FlightInstance(String departureTime, String gate, Aircraft aircraft) {
        this.departureTime = departureTime;
        this.gate = gate;
        this.aircraft = aircraft;
        this.status = FlightStatus.SCHEDULED;
    }

    public void updateStatus(FlightStatus newStatus) {
        this.status = newStatus;
        System.out.println("Flight status updated to: " + newStatus);
    }
}