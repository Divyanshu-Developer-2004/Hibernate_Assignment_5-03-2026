package com;

import java.util.Scanner;

public class Books_Driver {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BookOP bo=new BookOperations();
		boolean on=true;
		while (on) {
			System.out.println("\n");
			System.out.println("Enter 1 to insert books, 2 to view all books, 3 to delete books using ID , 4 to update price using id and author, 5 to display book details using title and 6 to exit ");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:bo.insertBook();
				break;
			case 2:bo.viewAllBooks();
				break;
			case 3:bo.deleteBookByBookID();
				break;
			case 4:bo.updatePriceUsingIDandAuthor();
				break;
			case 5:bo.displayBookByTitle();
				break;
			case 6:on=false;
				break;
			default: System.out.println("Invalid option....Please choose from 1,2,3,4,5, and 6");
			}
		}
		sc.close();
	}
}
