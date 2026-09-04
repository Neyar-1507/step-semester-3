package com.neyar.step.week4;

public class PaymentRunner {
	public static double totalCollected=0;
	public static void processTransaction(Payment payment, double amount) {
		if(payment instanceof CardPayment) {
			totalCollected+=((CardPayment) payment).payWithProcessingFee(amount);
		}
		else {
			payment.pay(amount);
			totalCollected+=amount;
		}
	}
	public static void main(String[] args) {
		Payment[] payments = {new CardPayment(), new Payment(), new CardPayment(), new Payment(), new CardPayment()}; 
		double[] amounts = {100, 50, 200, 75, 120};
		for(int i=0;i<5;i++) {
			processTransaction(payments[i],amounts[i]);
		}
		System.out.println("Total Collected: Rs" + totalCollected);

	}

}
