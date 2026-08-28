package com.neyar.step.week3;

public class Employee1 {
	String empName;
	double salary;
	static String companyName = "Bright Horizon Technologies";
	static int employeeCount = 0;
	
	public Employee1(String empName, double salary) {
		this.empName = empName;
		this.salary = salary;
		employeeCount++;
	}
	
	public static void printCompanyInfo() {
		System.out.println("Company Name: " + companyName);
		System.out.println("Employee Count: " + employeeCount);
	}
	
}
