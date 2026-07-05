package com.nit.Fprogramming___1_Nov_2025;

import java.util.function.Predicate;
import java.util.Scanner;

public class Q2 {
public static void main(String[] args) {
	Scanner sc  = new Scanner(System.in);
	System.out.println("Enter the sentence to : ");
	String str = sc.nextLine();
	
	Predicate <String> p = (sentence) -> sentence.contains("java");
	System.out.println("Present in the sentence : "+p.test(str));
}
}
