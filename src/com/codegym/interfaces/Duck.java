package com.codegym.interfaces;

public class Duck implements Swimable {

    @Override
    public void eat() {
        System.out.println("Eating...");
    }

    @Override
    public void relax() {
        System.out.println("Relaxing...");
    }

    @Override
    public void swim() {
        System.out.println("Swimming...");
    }
    
}
