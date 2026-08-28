package com.neyar.step.week3;

public class BookInventory {
	private String title;
	private String author;
	private int copiesAvailable;
	
	public BookInventory(String title, String author, int copiesAvailable) {
		this.title = title;
		this.author = author;
		this.copiesAvailable = copiesAvailable;
	}
	
	public void printEntry() {
		System.out.printf("%s by %s - %d copies available\n",title,author,copiesAvailable);
	}
}
