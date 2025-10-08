package com.codegym.interfaces;

public class AnonymousClass {
    
    public static void main(String[] args) {
        Flyable sparrow = new Flyable() {
            @Override
            public void fly() {
                System.out.println("Flying on sky...");
            }

            @Override
            public void perched() {
                System.out.println("Perched on trees...");
            }
        };

        System.out.println(Flyable.ZOO_NAME);
        System.out.println(sparrow.ZOO_NAME);
        sparrow.fly();
        sparrow.perched();
    }
}
