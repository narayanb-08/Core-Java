package com.nit.Lab;


import java.util.Arrays;
import java.util.Iterator;

public class Person {
   private String name;
   private int id ;
   
   public Person(String name, int id) {
	super();
	this.name = name;
	this.id = id;
   }

   public String getName() {
	return name;
   }

   public void setName(String name) {
	this.name = name;
   }

   public int getId() {
	return id;
   }

   public void setId(int id) {
	this.id = id;
   }
   
   
   @Override
public String toString() {
	return "Person [name=" + name + ", id=" + id + "]";
}
 
   public static void main(String[] args) {
	    Person p1=new Person("def", 1);
	    Person p2=new Person("abc", 2);
	    
	       int [] arr= {4,1,6,2,3};
	       Arrays.sort(arr);
	       System.out.println(Arrays.toString(arr));
	       
	      Person [] person= {p1,p2};
	      System.out.println(Arrays.toString(person));
	      
	       Arrays.sort(person, new CompareByName());
	      System.out.println(Arrays.toString(person));	      
   }      
}
//@Override
//public int compareTo(Person o) {
//	 return this.name.compareTo(o.name);
//   }
//   