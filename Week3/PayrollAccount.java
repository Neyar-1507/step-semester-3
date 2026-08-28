package com.neyar.step.week3;

public class PayrollAccount {
	private double basicSalary;
	private double bonus;
	
	public PayrollAccount(double basicSalary) {
		if(basicSalary < 0) {
			System.out.println("Basic Salary cannot be negative!");
			this.basicSalary = 0;
		}
		this.basicSalary = basicSalary;
	}
	public void creditBonus(double amount) {
		if(amount <= 0) {
			System.out.println("Amount cannot be negative");
		}
		else {
			bonus += amount;
		}
	}
	public void deductTax(double percent) {
		if(percent>100 && percent <0) {
			System.out.println("Percent out of range");
		}
		else {
			basicSalary = basicSalary - (basicSalary*percent);
		}
	}
	public double getNetSalary() {
		return basicSalary + bonus;
	}
	
}
