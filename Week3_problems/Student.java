package com.neyar.step.week3;

public class Student {
	public String name;
	public double attendance;
	public static String collegeName = "SRM Insitute of Science and Technology";
	public static int studentCount = 0;
	
	public Student(String name, double attendance) {
		this.name = name;
		this.attendance = attendance;
		studentCount++;
	}
	
	public static void printCollegeInfo(){
		System.out.println(collegeName);
		System.out.println("Students created: " + studentCount);
	}
	
	
}
