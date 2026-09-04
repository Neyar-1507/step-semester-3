package com.neyar.step.week4;

public class HostelFeeAccount extends FeeAccount{
	public static int feeCount = 0;
	public static int hostelFeeCount = 0;
	
	public static void processPayment(FeeAccount account, double amount) {
		if(account instanceof HostelFeeAccount) {
			System.out.println("Paid in two installments (hostel account)");
			hostelFeeCount++;
		}
		else {
			System.out.println("Paid in one go (day-scholar account");
			feeCount++;
		}
	}
	
	public static void main(String[] args) {
		FeeAccount[] accounts = {new HostelFeeAccount(), new HostelFeeAccount(), new FeeAccount(), new FeeAccount()};
		double amount = 60000;
		for(int i=0;i<4;i++) {
			processPayment(accounts[i],amount);
		}
		System.out.println("Hostel Accounts Processed: " + hostelFeeCount + " | Day-Scholar Accounts Processed: " + feeCount);
	}
}
