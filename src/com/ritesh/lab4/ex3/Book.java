package com.ritesh.lab4.ex3;

public class Book extends WrittenItem {

	public Book() {
	}

	public Book(int id,
				String title,
				int numCopies,
				String author) {

		super(id, title, numCopies, author);
	}

	@Override
	public String toString() {
		return "Book ["
				+ super.toString()
				+ "]";
	}
}