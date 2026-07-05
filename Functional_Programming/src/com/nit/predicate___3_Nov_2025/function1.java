//WAp to find the length of the string using function. 
package com.nit.predicate___3_Nov_2025;
import java.util.function.Function;
public class function1 {
	public static void main(String[] args) {
		String str = "Banana";
		Function<String,Integer> f = (s) -> s.length();
		System.out.println("Length of "+str+" : "+f.apply(str));
	}
}
