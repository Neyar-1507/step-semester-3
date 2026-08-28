package com.neyar.step.week3;


public class Employee {
	private String empId;
	private String empName;
	private double salary;
	private Boolean isIntern;
	
	public Employee(String empId, String empName, double salary) {
		this.empId = empId;
		this.empName = empName;
		this.salary = salary;
		this.isIntern = false;
	}
	
	public Employee(String empId, String empName) {
		this(empId, empName, 0);
		this.isIntern = true;
	}
	
	public void printProfile() {
		System.out.printf("%s | %s | Rs %d | Intern: %b\n",empId, empName, salary, isIntern);
	}
	

}
