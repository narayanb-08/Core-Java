package Collection_28_Nov;

import java.util.ArrayList;

/*Q1. You're organizing a seminar in your college and students register their
names one by one. Write a Java program to maintain the list of attendees.
Use the add() method of the Collection interface to add each student's
name as they register.
Display all the elements stored in all possible ways using user defined method.*/


import java.util.ArrayList;
import java.util.Iterator;

public class Seminar {
	public static void registerStudents(ArrayList<String> names) {
		System.out.println("Students registred for seminar: ");
		// displayDirectly(names);
		// displayUsingForEach(names);
		// dislayUsingTraditionalFor(names);
		displayUsingIterator(names);
	}

	public static void displayDirectly(ArrayList<String> names) {
		System.out.println(names);
	}

	public static void displayUsingForEach(ArrayList<String> names) {
		for (String nm : names) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(nm);
		}
	}

	public static void dislayUsingTraditionalFor(ArrayList<String> names) {
		for (int index = 0; index < names.size(); index++) {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(names.get(index));
		}
	}

	public static void displayUsingIterator(ArrayList<String> names) {
		Iterator<String> itr = names.iterator();// cursor object created on ArrayList
		while (itr.hasNext()) {
			String n = itr.next();
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println(n);
		}
	}

	public static void main(String[] args) {
		ArrayList<String> names = new ArrayList<String>();
		names.add("Raju");
		names.add("Ramesh");
		names.add("Vinod");
		names.add("Karan");
		registerStudents(names);
	}
}