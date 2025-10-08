package com.codegym.abstract_class;

public class Student extends Person {
    private int id;
    private String name;

    public Student(int id, String name, String organization) {
        super(organization);
        this.id = id;
        this.name = name;
    }
    
    @Override
    public void displayInfo() {
        System.out.println("Student [organization=" + organization + ", id=" + id + ", name=" + name + "]");
    }
}
