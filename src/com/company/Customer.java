package com.company;
import java.util.List;

public class Customer extends com.company.Person {
    private String frequentFlyerNumber;

    public Customer(String name, String email, com.company.Account account, String flyerNum) {
        super(name, email, account);
        this.frequentFlyerNumber = flyerNum;
    }

    public List<Object> getItineraries() {
        return null;
    }
}