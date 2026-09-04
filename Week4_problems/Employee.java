package com.neyar.step.week4;

public class Employee {
	public String empId;
	public double salary;
	
	public Employee(String empId, double salary) {
		this.empId = empId;
		this.salary = salary;
	}
	
	public void raiseSalary(double salary) {
		this.salary+=salary;
	}
	public void display() {
		System.out.printf("%s | Final Salary: Rs%.2f\n",empId,salary);
	}
	
	public static void main(String[] args) {
		String[] empIds = {"E-101", "E-102", "E-103", "E-104"};
		double[] salaries = {40000, 55000,62000, 48000};
		Employee emp;
		for(int i=0;i<empIds.length;i++) {
			emp = new Employee(empIds[i],salaries[i]);
			emp.raiseSalary(5000);
			emp.display();
		}
		
	}
}
