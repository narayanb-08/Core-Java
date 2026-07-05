package com.nit.Lab;


	/*
	 *   Lexographically      String    compareTo()  string class method 
	 *   
	 *     |- It will compare character by character 
	 *        
	 *        |- it will check if the length of both the string is same 
	 *           and character of both the string is same then it will
	 *           0 as result 
	 *           
	 *            eg:   String s1="hello";             ans = 0
		                String s2="hello";
	 *           
	 *        |- if the length is same but the character are diff 
	 *           then it will depends upon 2 way
	 *                  eg:   String s1="hello";
		                      String s2="apple";
		                      
	 *             |- if the 1st string character is > than the next string 
	 *                 character it will return the diff between the character
	 *                 in +ve 
	 *                             h= 104   =    ans 7 
	 *                             a= 97
	 *                 
	 *                 
	 *             |- - if the 1st string character is < than the next string 
	 *                 character it will return the diff between the character
	 *                 in -ve 
	 *                    eg:   String s1= "aello";//   97      =ans  -7
		                         String s2="hpple";//   104
	 *                 
	 *              
	 *        |- if the length is not same then it will depends upon 2 way 
	 *        
	 *                eg:    String s1="hellohi";
		                     String s2="hello";
		                      
	 *            |-  if the 1st string length is >  than the next string 
	 *                length it will return the result in the diff 
	 *                between the length in +ve 
	 *                  // ans 2
	 *                
	 *            |-  if the 1st string length is <  than the next string 
	 *                length it will return the result in the diff 
	 *                between the length in -ve
	 *                 // ans -2
	 */
		//   zebra   ant  bat   cat
		//    ant   zebra bat   cat 
		//    ant   bat  zebra  cat
		//    ant   bat  cat    zebra 
		
		//     10  -2   15  3  1   2


public class Comparable_Comparator {
	  public static void main(String[] args) {
		  String s1="hello";
		  String s2="hellohi";
		    System.out.println(s1.compareTo(s2));
	}
	}

