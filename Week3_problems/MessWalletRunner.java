package com.neyar.step.week3;
import java.util.Scanner;

public class MessWalletRunner {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter opening balance: ");
		double balance = sc.nextDouble();
		MessWallet mw = new MessWallet(balance);
		System.out.print("Enter amount to topup: ");
		double amount = sc.nextDouble();
		mw.topUp(amount);
		
		System.out.print("Enter amount to deduct: ");
		amount = sc.nextDouble();
		mw.deduct(amount);
		
		System.out.println("Final Balance: " + mw.getBalance());
		sc.close();

	}

}
