package com.neyar.step.week4;

public class ParkingTicket {
	String vehicleNumber;
	double ratePerMinute;
	
	public ParkingTicket(String vehicleNumber, double ratePerMinute) {
		this.vehicleNumber = vehicleNumber;
		this.ratePerMinute = ratePerMinute;
	}
	
	public final double calculateFine(int overstayMinutes) {
		return overstayMinutes*ratePerMinute;
	}
	public final void printReceipt(int overstayMinutes) {
		if(overstayMinutes > 0) {
			System.out.printf("%s - Fine: Rs %.2f\n",vehicleNumber,calculateFine(overstayMinutes));
		}
		else {
			System.out.printf("%s - No fine, within allotted time\n",vehicleNumber);
		}
		
	}
}
