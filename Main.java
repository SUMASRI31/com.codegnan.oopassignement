package com.codegnan.oopassignment;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		        // Create two book objects
		        Book book1 = new Book("The Alchemist", "Paulo Coelho");
		        Book book2 = new Book("To Kill a Mockingbird", "Harper Lee");

		        // Display initial information
		        book1.displayInfo();
		        book2.displayInfo();

		        // Borrow the first book
		        book1.borrowBook();

		        // Try borrowing the same book again
		        book1.borrowBook();

		        // Return the first book
		        book1.returnBook();

		        // Try returning the same book again
		        book1.returnBook();

		        // Display updated information for book1
		        book1.displayInfo();
		    }
		


	}


