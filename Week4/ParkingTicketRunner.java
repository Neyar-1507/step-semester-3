package com.neyar.step.week4;

public class ParkingTicketRunner {

	public static void main(String[] args) {
		String[] vehicleNumbers = {"TN09AB1234","TN22CD5678","TN09EF9012","TN10GH3456"};
		double[] ratePerMinute = {2,2,3,2};
		int[] overstayMinute = {15,0,-5,8};
		
		ParkingTicket[] pt = new ParkingTicket[4];
		for(int i=0;i<vehicleNumbers.length;i++) {
			pt[i] = new ParkingTicket(vehicleNumbers[i],ratePerMinute[i]);
			pt[i].printReceipt(overstayMinute[i]);
		}

	}

}
