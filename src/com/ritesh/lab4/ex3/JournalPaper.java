package com.ritesh.lab4.ex3;

public class JournalPaper extends WrittenItem {

	private int yearPublished;

	public JournalPaper() {
	}

	public JournalPaper(int id,
						String title,
						int numCopies,
						String author,
						int yearPublished) {

		super(id, title, numCopies, author);
		this.yearPublished = yearPublished;
	}

	public int getYearPublished() {
		return yearPublished;
	}

	public void setYearPublished(int yearPublished) {
		this.yearPublished = yearPublished;
	}

	@Override
	public String toString() {

		return "JournalPaper ["
				+ super.toString()
				+ ", Year Published="
				+ yearPublished
				+ "]";
	}
}
