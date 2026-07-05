package com.nit.classProgram;
import java.util.Scanner;
public class Number {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
	
		try {
			Integer i = Integer.parseInt(str);
			System.out.println(i);
		}
		catch(NumberFormatException e) {
			System.err.println("You have enter invalid number");
		}
		sc.close();
	}
}

