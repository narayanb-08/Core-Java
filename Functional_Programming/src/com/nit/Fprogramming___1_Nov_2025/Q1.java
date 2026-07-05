package com.nit.Fprogramming___1_Nov_2025;

import java.util.function.Predicate;
import java.util.Scanner;

public class Q1 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the number to check it even or not: ");
	int num = sc.nextInt();
	Predicate<Integer> p = (n)-> n%2==0;
	System.out.println(num+" is Even : "+p.test(num));
}
}
