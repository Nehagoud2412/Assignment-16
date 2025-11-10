package com.codegnan.assignment16;

import java.util.Scanner;

public class Loan {
    int loanId;
    String customerName;
    double loanAmount;
    String loanType;
    double interestRate;

    // Default constructor
    Loan() {
        System.out.println("=== SafeBank Loan Interest Calculator ===");
    }

    // Parameterized constructor using constructor chaining
    Loan(int loanId, String customerName, double loanAmount, String loanType) {
        this(); // calls the default constructor
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
        this.loanType = loanType;
        this.interestRate = this.getInterestRate(); // set interest based on loan type
    }

    // Method to get interest rate based on loan type
    double getInterestRate() {
        if (this.loanType.equalsIgnoreCase("Home"))
            return 8.0;
        else if (this.loanType.equalsIgnoreCase("Car"))
            return 9.0;
        else if (this.loanType.equalsIgnoreCase("Personal"))
            return 11.0;
        else
            return 0.0; // default if invalid type
    }

    // Method to calculate total payable amount
    double calculateTotalPayable() {
        return this.loanAmount + (this.loanAmount * this.interestRate / 100);
    }

    // Method to display loan details
    void displayLoanDetails() {
        System.out.println("Loan Details:");
        System.out.println("Loan ID: " + this.loanId);
        System.out.println("Customer Name: " + this.customerName);
        System.out.println("Loan Amount: " + this.loanAmount);
        System.out.println("Loan Type: " + this.loanType);
        System.out.println("Total Payable: " + this.calculateTotalPayable());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input format: loanId customerName loanAmount loanType
        int loanId = sc.nextInt();
        String customerName = sc.next();
        double loanAmount = sc.nextDouble();
        String loanType = sc.next();

        // Create object using constructor chaining
        Loan loan = new Loan(loanId, customerName, loanAmount, loanType);

        // Display loan details
        loan.displayLoanDetails();
    }
}
