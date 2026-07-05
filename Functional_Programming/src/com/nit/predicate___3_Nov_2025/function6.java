package com.nit.predicate___3_Nov_2025;
//WAP to find the length of an array using function.

import java.util.function.Function;
import java.util.Scanner;
public class function6 {
public static void main(String[] args) {
		int arr[] = {10,20,30,40,50};
		Function<int [],Integer> f = (a) -> a.length;
		System.out.println("Length of the array: "+f.apply(arr));
	
	
	
}
}
