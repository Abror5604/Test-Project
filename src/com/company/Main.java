package com.company;

public class Main {
    public static void main(String[] args) {

        Account adminAcc = new Account();

        Admin boss = new Admin("Abror Omonboyev", "abror@gmail.com", adminAcc);

        Flight f1 = new Flight("HY101");

        Airport a1 = new com.company.Airport("Tashkent internation airpot", "TIA");

        boss.addFlight(f1,a1);


    }
}