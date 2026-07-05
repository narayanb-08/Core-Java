//WAP to enter your UPI ID ond extract only the domain.
//Input: jagannath@ybl
//output: @ybl

package com.nit.predicate___3_Nov_2025;
import java.util.function.Function;
import java.util.Scanner;
public class function5 {
	 public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		
		String upi = sc.nextLine();
		
		Function<String,String> f = (s) -> s.substring(s.indexOf('@'));
		System.out.println("Domain for upi entered "+f.apply(upi));
	}
}
