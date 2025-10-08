package com.codegym.interfaces;

public class AirPlane implements Flyable, Fuelable {

    @Override
    public void fly() {
        System.out.println("Start the engine to fly");
    }

    @Override
    public void perched() {
        System.out.println("Use wheels to land on the runway");
    }

    @Override
    public void refueling() {
        System.out.println("Refuel with gasoline");
    }
}
