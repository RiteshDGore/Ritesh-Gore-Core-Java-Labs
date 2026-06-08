package com.ritesh.lab4.ex3;

public class Exercise3 {
	public static void main(String[] args) {

		Book book = new Book(101,"Core Java",5,"Cay Horstmann");

		JournalPaper paper = new JournalPaper(102,"AI Research",3,"John Smith",2024);

		Video video = new Video(201,"Avengers",2,180,"Russo Brothers","Action",2019);

		CD cd = new CD(301,"Best Hits",10,60,"Arijit Singh","Music");

		book.print();
		paper.print();
		video.print();
		cd.print();

		System.out.println("\nAfter Checkout:");

		book.checkOut();

		book.print();

		System.out.println("\nAfter CheckIn:");

		book.checkIn();

		book.print();

		System.out.println("\nAfter Adding Copies:");

		book.addItem(5);

		book.print();
	}
}
