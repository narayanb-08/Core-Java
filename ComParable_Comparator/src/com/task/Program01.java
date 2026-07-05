package com.task;

class Parent{
	 void m1() {
		  System.out.println("Parent class method");
	 }
}

class Child extends Parent{
	 void m1() {
		 System.out.println("Child class method");
	 }
}
public class Program01 {
 public static void main(String[] args) {
	   Parent p=new Child();
	   p.m1();
	    
	  // Child c=new Parent();
	   
	   Child ch= (Child) p;// new Parent();
	   ch.m1();
	   
	    Object ob= new Integer(10);
	    Object ob1=new String();
	    Object ob2=new Child();
	    
	    
	     Integer i1=(Integer) ob;// new Integer()
	     System.out.println(i1);
	     
	         Object [] arr= {1,"hello",40.5f};
	           for(Object data: arr) {
	        	        if(data instanceof String) {
	        	        	     String result= (String) data;
	        	        	     System.out.println(result);
	        	        }
	           }
}
}
