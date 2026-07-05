package com.nit.classProgram;
import java.util.Scanner;
public class Array1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int arr[] = {10,20,30};
		int index = sc.nextInt();
		try {
			System.out.println(arr[index]); 
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Accessed beyond the index of array.Try again.");
		}
		sc.close();
	}
}
