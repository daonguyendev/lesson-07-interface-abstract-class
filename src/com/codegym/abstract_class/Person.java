package com.codegym.abstract_class;

public abstract class Person {
    public String organization;

    public Person(String organization) {
        this.organization = organization;
    }
    
    public abstract void displayInfo();

    public void greeting() {
        System.out.println("Hello");
    }
}
