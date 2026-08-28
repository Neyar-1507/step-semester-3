package com.neyar.step.week3;

import java.util.Objects;

public class HallTicketRunner {

	public static void main(String[] args) {
		
		HallTicket priya = new HallTicket("Priya",0);
		HallTicket copy = priya;
		copy.seatNumber = 45;
		
		HallTicket seperte = new HallTicket("Priya",0);
		System.out.println("Priya's Seat Number(via first variable): "+priya.seatNumber);
		System.out.println("copy == priya: " + Objects.equals(priya, copy));
		System.out.println("seperate == priya: " + Objects.equals(priya, seperte));
	}

}
