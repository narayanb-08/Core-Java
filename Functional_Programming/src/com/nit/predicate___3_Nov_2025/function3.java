//WAP to find the 
package com.nit.predicate___3_Nov_2025;

import java.util.function.Function;

public class function3 {
public static void main(String[] args) {
	Function<Integer,Integer> f = (n) -> n*n;
	int num = 10;
	System.out.println("Square of "+num+" : "+f.apply(num));
}
}
