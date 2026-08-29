package com.neyar.step.week3;
import java.util.Scanner;

public class CourseRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter theory course details: ");
		System.out.print("Enter course code: ");
		String code = sc.nextLine();
		System.out.print("Enter course title: ");
		String title = sc.nextLine();
		System.out.print("Enter credits: ");
		int credits = sc.nextInt();
		Course c1 = new Course(code,title,credits);
		
		System.out.println("Enter lab course details: ");
		System.out.print("Enter course code: ");
		code = sc.nextLine();
		System.out.print("Enter course title: ");
		title = sc.nextLine();
		System.out.print("Enter credits: ");
		credits = sc.nextInt();
		System.out.print("Enter lab credits: ");
		int labCredits = sc.nextInt();
		Course c2 = new Course(code,title,credits, labCredits);
		
		System.out.printf("%s total credits: %d",c1.code,c1.totalCredits());
		System.out.printf("%s total credits: %d",c2.code,c2.totalCredits());
		sc.close();
	}

}
