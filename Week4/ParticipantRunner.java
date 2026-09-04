package com.neyar.step.week4;

public class ParticipantRunner {

	public static void main(String[] args) {
		String[] names = {"Ravi", "Meera", "Karthik", "Divya"};
		String[] teamNames = {"ByteBusters", "", "CodeCrafters", ""};
		Participant p;
		for(int i=0;i<4;i++) {
			if(teamNames[i].isEmpty()) {
				p = new Participant(names[i]);
				p.display();
			}
			else {
				p = new Participant(names[i],teamNames[i]);
				p.display();
			}
		}
	}

}
