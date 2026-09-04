package com.neyar.step.week4;

public class College {
	public String name;
	public static String collegeName;
	public static int academicYear;
	
	static {
		collegeName = "SRM Institute of Science and Technology";
		academicYear = 2026;
		System.out.println("College info loaded");
	}
	
	public College(String name) {
		this.name = name;
	}

	public static void main(String[] args) {
		String[] names = {"Ravi", "Meera", "Karthik", "Divya","Anitha"};
		College[] c = new College[5];
		for(int i=0;i<5;i++) {
			c[i] = new College(names[i]);
			System.out.println("Student record created: " + c[i].name);
		}
	}

}
