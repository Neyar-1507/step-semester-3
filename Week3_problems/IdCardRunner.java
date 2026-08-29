package com.neyar.step.week3;

import java.util.Objects;

public class IdCardRunner {

	public static void main(String[] args) {
		IdCard ravi = new IdCard("Ravi", 0);
		IdCard duplicate = ravi;
		duplicate.booksIssued = 3;
		IdCard seperate = new IdCard("Ravi",0);
		
		System.out.println("Ravi's booksIssued (via first variable): " + ravi.booksIssued);
		System.out.println("duplicate == ravi: " + Objects.equals(duplicate, ravi));
		System.out.println("seperate == ravi: " + Objects.equals(seperate, ravi));

	}

}
