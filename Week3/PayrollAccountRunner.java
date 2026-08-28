package com.neyar.step.week3;
import java.util.Scanner;

public class PayrollAccountRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter basic salary: ");
		double basicSalary = sc.nextDouble();
		PayrollAccount pa = new PayrollAccount(basicSalary);
		
		System.out.print("Enter bonud to credit: ");
		int bonus = sc.nextInt();
		pa.creditBonus(bonus);
		
		System.out.print("Enter percentage to deduct for tax: ");
		double percent = sc.nextDouble();
		pa.deductTax(percent);
		
		System.out.println("Net Salary: " + pa.getNetSalary());
		sc.close();
	}

}
