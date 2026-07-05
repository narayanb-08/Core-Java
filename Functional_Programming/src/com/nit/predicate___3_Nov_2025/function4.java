//Enter a String and enter a index for which you want to get the character presrnt
package com.nit.predicate___3_Nov_2025;
import java.util.function.Function;
import java.util.Scanner;
public class function4 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	String str = sc.nextLine();
	int index = sc.nextInt();
	Function<String,Character> f = (s) -> s.charAt(index);
	System.out.println("Character at index "+index+" in "+str+" : "+f.apply(str));
}
}
