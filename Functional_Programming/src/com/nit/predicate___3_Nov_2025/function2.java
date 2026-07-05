//WAP to take a String and convert it into uppercase and display using function.
package com.nit.predicate___3_Nov_2025;
import java.util.function.Function;
public class function2 {
public static void main(String[] args) {
	String s = "java"; 
	Function<String,String> f = (str) -> str.toUpperCase(); 
	System.out.println(""+f.apply(s));
}
}
