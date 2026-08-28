package com.neyar.step.week3;
import java.util.Scanner;

public class BookInventoryRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BookInventory[] bk = new BookInventory[4];
		
		for(int i=0;i<4;i++) {
			System.out.print("Enter title: ");
			String title = sc.nextLine();
			System.out.print("Enter author: ");
			String author = sc.nextLine();
			System.out.print("Enter title: ");
			int copies = sc.nextInt();
			bk[i] = new BookInventory(title,author,copies);
		}
		for(int i=0;i<4;i++) {
			bk[i].printEntry();
		}
		sc.close();
	}

}
