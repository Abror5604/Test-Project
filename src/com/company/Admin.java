package com.company;

public class Admin extends com.company.Person {
    public Admin(String name, String email, Account account) {
        super(name, email, account);
    }

    public boolean addFlight(com.company.Flight flight, com.company.Airport airport) {
        System.out.println("Admin " + getName() +"("+ getEmail() +")"+ " added a new flight to "+airport.getName());
        return true;
    }
}