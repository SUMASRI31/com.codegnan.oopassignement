package com.codegnan.oopassignment;


	public class Book {
	    // Private instance variables
	    private String title;
	    private String author;
	    private boolean isAvailable;

	    // Constructor to initialize book title and author
	    public Book(String title, String author) {
	        this.title = title;
	        this.author = author;
	        this.isAvailable = true; // default availability
	    }

	    // Method to borrow a book
	    public void borrowBook() {
	        if (isAvailable) {
	            isAvailable = false;
	            System.out.println("'" + title + "' has been borrowed successfully.");
	        } else {
	            System.out.println("'" + title + "' is already borrowed.");
	        }
	    }

	    // Method to return a book
	    public void returnBook() {
	        if (!isAvailable) {
	            isAvailable = true;
	            System.out.println("'" + title + "' has been returned successfully.");
	        } else {
	            System.out.println("'" + title + "' was not borrowed.");
	        }
	    }

	    // Method to display book information
	    public void displayInfo() {
	        System.out.println("=== Book Information ===");
	        System.out.println("Title: " + title);
	        System.out.println("Author: " + author);
	        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
	        System.out.println("========================\n");
	    }
	}


