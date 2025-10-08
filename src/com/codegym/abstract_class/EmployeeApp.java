package com.codegym.abstract_class;

public class EmployeeApp {
    
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "Charlie", "KMS", "Frontend Developer");
        Employee e2 = new Employee(2, "Danie", "KMS", "Backend Developer");

        // Cannot instantiate the type Person
        // Person e3 = new Person("KMS");

        e1.displayInfo();
        e2.displayInfo();
    }
}
