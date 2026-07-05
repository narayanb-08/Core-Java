/*WAP to create two different custom threads,ask value of number of iterations to be done by user
  -- Create parameterized constructor to receive the no. of iterations.
  -- Overrride run method to execute a loop for n no. of iterations based on users input.
  -- Take an instance variable to initialize no. of iterations*/

package com.nit.classProgram;
import java.util.Scanner;

class s{
	
}

public class sampleThreadProgram {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number of iterations: ");
		int iterate = sc.nextInt();
		
		sc.close();
	}
}
