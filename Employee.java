package com.codegnan.assignment16;

import java.util.Scanner;

public class Employee {
    int empId;
    String name;
    double salary;
    int experience;

    // Default constructor
    Employee() {
        System.out.println("=== TechNova Employee Bonus System ===");
    }

    // Parameterized constructor with constructor chaining
    Employee(int empId, String name, double salary, int experience) {
        this(); // calling default constructor
        this.empId = empId;
        this.name = name;
        this.salary = salary;
        this.experience = experience;
    }

    // Method to calculate bonus based on experience
    double calculateBonus() {
        double bonus;
        if (this.experience < 3)
            bonus = 0.05 * this.salary;
        else if (this.experience <= 7)
            bonus = 0.10 * this.salary;
        else
            bonus = 0.15 * this.salary;
        return bonus;
    }

    // Method to display employee details
    void displayEmployee() {
        System.out.println("Employee ID: " + this.empId);
        System.out.println("Name: " + this.name);
        System.out.println("Salary: " + this.salary);
        System.out.println("Experience: " + this.experience + " years");
        System.out.println("Bonus: " + this.calculateBonus());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input Format: empId name salary experience
        int empId = sc.nextInt();
        String name = sc.next();
        double salary = sc.nextDouble();
        int experience = sc.nextInt();

        // Creating employee object
        Employee emp = new Employee(empId, name, salary, experience);

        // Display details
        emp.displayEmployee();
    }
}
