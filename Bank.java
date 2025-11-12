package com.codegnan.oopassignment;
import java.util.Scanner;
public class Bank {
	
	    // Instance variables
	    private String accountHolder;
	    private String accountNumber;
	    private double balance;

	    // Method to initialize account details
	    public void createAccount() {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter Account Holder Name: ");
	        accountHolder = sc.nextLine();

	        System.out.print("Enter Account Number: ");
	        accountNumber = sc.nextLine();

	        System.out.print("Enter Initial Balance: ");
	        balance = sc.nextDouble();

	        System.out.println("Account created successfully!\n");
	    }

	    // Method to deposit money
	    public void deposit(double amount) {
	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Deposited: ₹" + amount);
	        } else {
	            System.out.println("Invalid deposit amount!");
	        }
	    }

	    // Method to withdraw money
	    public void withdraw(double amount) {
	        if (amount > 0 && amount <= balance) {
	            balance -= amount;
	            System.out.println("Withdrawn: ₹" + amount);
	        } else if (amount > balance) {
	            System.out.println("Insufficient balance!");
	        } else {
	            System.out.println("Invalid withdrawal amount!");
	        }
	    }

	    // Method to display account details
	    public void displayAccountInfo() {
	        System.out.println("=== Account Details ===");
	        System.out.println("Account Holder: " + accountHolder);
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Current Balance: ₹" + balance);
	        System.out.println("========================\n");
	    }
	}


