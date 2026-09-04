package com.neyar.step.week4;

public class Participant {
	String name;
	String teamName;
	boolean registered;
	
	public Participant(String name, String teamName){
		this.name = name;
		this.teamName = teamName;
		this.registered = true;
	}
	
	public Participant(String name){
		this(name,"Unknown");
	}
	
	public void display() {
		System.out.printf("%s | %s | Registered: %b\n",name,teamName,registered);
	}
}
