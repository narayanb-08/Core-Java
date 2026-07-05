package com.nit.Consumer;
//Accept a number as an integer and check it is positive or negative . 

import java.util.function.Consumer;
public class PositiveOrNegative {
	public static void main(String[] args) {
		Consumer <Integer> c = (n) -> {
					if(n>0) {
						System.out.println(n+" is positive");
					}
					else {
						System.out.print(n+" is negative");
					}
		};
		c.accept(10);
	}
}
