package com.neyar.step.week3;

public class MessWallet {
	private double balance;
	
	public MessWallet(double balance) {
		if(balance < 0) {
			System.out.println("Balance cannot be negative");
			this.balance = 0;
		}
		this.balance = balance;
	}
	
	public void topUp(double amount) {
		if(amount<=0) {
			System.out.println("Topup rejected: Amount cannot be negative");
		}
		else {
			balance+=amount;
			System.out.println("Balance after topup: " + balance);
		}
	}
	
	public void deduct(double amount) {
		if(amount > balance) {
			System.out.println("Deduct rejected: Insufficient Balance");
		}
		else {
			balance -= amount;
		}
	}
	
	public double getBalance() {
		return balance;
	}
	
	
}
