package com.neyar.step.week3;

public class PlacementRecord {
	String studentName;
	String company;
	double packageLpa;
	
	public PlacementRecord(String studentName, String company, double packageLpa) {
		this.studentName = studentName;
		this.company = company;
		this.packageLpa = packageLpa;
	}
	
	public void printRecord() {
		System.out.printf("%s -> %s @ %l LPA\n",studentName, company, packageLpa);
	}
}
