package com.codegym.abstract_class;

public class StudentApp {
    
    public static void main(String[] args) {
        Student s1 = new Student(1, "Alice", "CodeGym");
        Student s2 = new Student(2, "Bob", "CodeGym");

        s1.displayInfo();
        s2.displayInfo();
    }
}
