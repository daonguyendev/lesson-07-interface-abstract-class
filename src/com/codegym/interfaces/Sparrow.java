package com.codegym.interfaces;

public class Sparrow implements Flyable, Animal {
    
    @Override
    public void fly() {
        System.out.println("Flap your wings to fly");
    }

    @Override
    public void perched() {
        System.out.println("Use feet to perch on trees");
    }

    @Override
    public void eat() {
        System.out.println("Catch worms on trees to eat");
    }
}
