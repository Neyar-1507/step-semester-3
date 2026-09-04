package com.neyar.step.week4;

public class MembershipCard {
	public static String libraryName;
	public static String validUntil;
	public String studentName;
	
	static {
		libraryName = "SRM Central Library";
		validUntil = "May 2027";
		System.out.println("Library info loaded");
	}
	public MembershipCard(String studentName) {
		this.studentName = studentName;
	}
	
	public static void main(String[] args) {
		String[] names = {"Ananya", "Rohan", "Priya", "Arjun","Sneha"};
		MembershipCard[] mc = new MembershipCard[5];
		for(int i=0;i<5;i++) {
			mc[i] = new MembershipCard(names[i]);
			System.out.println("Membership Card issued: " + mc[i].studentName);
		}
	}
}
