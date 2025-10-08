package com.codegym.abstract_class;

public class Employee extends Person {
    private int id;
    private String name;
    private String title;

    public Employee(int id, String name, String organization, String title) {
        super(organization);
        this.id = id;
        this.name = name;
        this.title = title;
    }

    @Override
    public void displayInfo() {
        System.out.println("Employee [organization=" + organization + ", id=" + id + ", name=" + name + ", title=" + title + "]");
    }
}
