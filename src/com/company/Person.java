package com.company;

public abstract class Person {
    private String name;
    private Address address;
    private String email;
    private String phone;
    private com.company.Account account;

    public Person(String name, String email, com.company.Account account) {
        this.name = name;
        this.email = email;
        this.account = account;
    }

    public String getName() {
        return name;
    }
    public String getEmail(){
        return email;
    }
}