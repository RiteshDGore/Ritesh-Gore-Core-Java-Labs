package com.ritesh.lab4.ex3;

public class CD extends MediaItem {

	private String artist;
	private String genre;

	public CD() {
	}

	public CD(int id,
			  String title,
			  int numCopies,
			  int runtime,
			  String artist,
			  String genre) {

		super(id, title, numCopies, runtime);

		this.artist = artist;
		this.genre = genre;
	}

	@Override
	public String toString() {

		return "CD ["
				+ super.toString()
				+ ", Artist=" + artist
				+ ", Genre=" + genre
				+ "]";
	}
}