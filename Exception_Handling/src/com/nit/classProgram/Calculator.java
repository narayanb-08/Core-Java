package com.nit.classProgram;
import java.util.Scanner;
public class Calculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the first number: ");
		int num1 = sc.nextInt();
		System.out.print("Enter the second number: ");
		int num2 = sc.nextInt();
		int c = 0;
		try{
			c=num1/num2;
			System.out.println("Result: "+c);
		}
		catch(ArithmeticException e) {
			System.err.println("WARNING!!! Dont divide any number by 0");
		}
		sc.close();
		
	}
}
