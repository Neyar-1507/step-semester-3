package com.neyar.step.week3;
import java.util.Scanner;

public class PlacementRecordRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		PlacementRecord[] pr = new PlacementRecord[3]; 
		for(int i=0;i<3;i++) {
			System.out.print("Enter student name: ");
			String name = sc.nextLine();
			System.out.print("Enter company name: ");
			String company = sc.nextLine();
			System.out.print("Enter package: ");
			double packageLpa = sc.nextDouble();
			pr[i] = new PlacementRecord(name,company,packageLpa);
		}
		for(int i=0;i<3;i++) {
			pr[i].printRecord();
		}
		sc.close();
	}
}
