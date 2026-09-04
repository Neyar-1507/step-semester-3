package com.neyar.step.week4;

public class LibraryBook {
	public String title;
	public String isbn;
	
	public LibraryBook(String title, String isbn) {
		this.title = title;
		this.isbn = isbn;
	}
	
	public LibraryBook(String title) {
		this(title, "PENDING");
	}
	
	public void display() {
		System.out.printf("%s | %s | Catalogued: true\n",title,isbn);
	}
	
	public static void main(String[] args) {
		String[] titles = {"Clean Code", "Untitled Draft", "1984","Notes"};
		String[] isbns = {"978-0132350884", "", "9780451524935", ""};
		LibraryBook lb;
		for(int i=0;i<4;i++) {
			if(isbns[i].isEmpty()) {
				lb = new LibraryBook(titles[i]);
			}
			else {
				lb = new LibraryBook(titles[i], isbns[i]);
			}
			lb.display();
		}
	}
}
