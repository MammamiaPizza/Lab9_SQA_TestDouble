package com.work.Lab9_673380271_3;

public class Movie {
	
	private String name;
	private String type;
	private String genre;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public Movie(String name, String type, String genre) {
		this.name = name;
		this.type = type;
		this.genre = genre;
	}
	
	

}
