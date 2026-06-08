package com.ritesh.lab4.ex3;

public abstract class Item {

	private int id;
	private String title;
	private int numCopies;

	public Item() {
	}

	public Item(int id, String title, int numCopies) {
		this.id = id;
		this.title = title;
		this.numCopies = numCopies;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getNumCopies() {
		return numCopies;
	}

	public void setNumCopies(int numCopies) {
		this.numCopies = numCopies;
	}

	public void checkIn() {
		numCopies++;
	}

	public void checkOut() {
		if (numCopies > 0) {
			numCopies--;
		}
	}

	public void addItem(int copies) {
		numCopies += copies;
	}

	public void print() {
		System.out.println(this);
	}

	@Override
	public String toString() {
		return "ID=" + id +
				", Title=" + title +
				", Copies=" + numCopies;
	}
}