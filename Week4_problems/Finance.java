package com.neyar.step.week4;

public class Finance {
	public String regNo;
	public double totalFees;

	public Finance(String regNo, double totalFees) {
		this.regNo = regNo;
		this.totalFees = totalFees;
	}
	
	public final double calculateLateFee(int daysLate) {
		if(daysLate <= 0) {
			return 0;
		}
		else {
			return totalFees + (totalFees*(daysLate/100));
		}
	}
	
	public final void printSummary(int daysLate) {
		if(daysLate<=0) {
			System.out.printf("%s - On time, no late fee\n",regNo);
		}
		else {
			System.out.printf("%s | Total Fee: Rs %.2f | Late Fee: Rs %.2f", regNo, totalFees, calculateLateFee(daysLate));
		}
	}
}
