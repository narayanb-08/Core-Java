package com.nit.classProgram;
class Voter{
	int age;
	Voter(int age){
		this.age = age;
	}
	public void checkEligiblity(int age)throws Exception {
		if(age >= 18) {
			System.out.println("Eligible for Voting...");
		}
		else {
			System.out.println("Not eligible for voting...");
		}
	}
}
public class Voting {
	public static void main(String[] args) {
		Voter v = new Voter(17);
		try {
			v.checkEligiblity(v.age);
		}
		catch(Exception e) {
			
		}
		
	}
}
