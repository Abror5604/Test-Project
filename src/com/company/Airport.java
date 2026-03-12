package com.company;

public class Airport {
    private String name;
    private String code; // e.g., "TAS" or "JFK"
    private Address address;

    public Airport(String name, String code) {
        this.name = name;
        this.code = code;
    }

    public Airport() {

    }

    public String getName(){
        return name;
    }

    public String getCode(){
        return code;
    }
}