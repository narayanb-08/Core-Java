package com.nit.Fprogramming___1_Nov_2025;

import java.util.function.Predicate;
import java.util.Scanner;

public class Q3 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a number to check it is positive or not.");
	int number = sc.nextInt();
	
	Predicate <Integer> p = (n) -> n >= 0;
	System.out.println(p.test(number));
}
}
