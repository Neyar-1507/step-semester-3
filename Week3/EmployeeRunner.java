package com.neyar.step.week3;
import java.util.Scanner;

public class EmployeeRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter details for permanent employee:");
		
		System.out.print("Enter Employee Id: ");
		String empId = sc.nextLine();
		System.out.print("Enter employee name: ");
		String empName = sc.nextLine();
		System.out.print("Enter salary: ");
		double salary = sc.nextDouble();
		
		Employee e1 = new Employee(empId, empName, salary);
		
		System.out.println("Enter details for intern:");
		
		System.out.print("Enter Employee Id: ");
		empId = sc.nextLine();
		System.out.print("Enter employee name: ");
		empName = sc.nextLine();
		
		Employee e2 = new Employee(empId, empName);
		
		e1.printProfile();
		e2.printProfile();
		sc.close();
		

	}

}
