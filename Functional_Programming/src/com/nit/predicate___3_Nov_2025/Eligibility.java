//WAP to check a person is eligible for DL or not.
package com.nit.predicate___3_Nov_2025;
import java.util.function.Predicate;
import java.util.Scanner;
public class Eligibility {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		System.out.println("Enter the age");
		int age = sc.nextInt();
		
		Predicate <Integer> p = (a) -> age>=18;
		p.test(age);
		
	}

}
