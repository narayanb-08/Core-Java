package com.nit.Consumer;

import java.util.function.Consumer;

public class Employee {
	String name;
	double salary;
	String designation;
	Employee(String name,double salary,String designation){
		this.name=name;
		this.salary = salary;
		this.designation = designation;
	}
	@Override
	public String toString() {
		return "Employee [Name=" + name + ", Salary=" + salary + ", Designation=" + designation + "]";
	}
	public static void main(String[] args) {
		Employee e1 = new Employee("james",90000,"Software Developer");
		Employee e2 = new Employee("Mark",50000,"HR");
		Employee e3 = new Employee("Martin",70000,"Test Engineer");
		Employee emp[] = {e1,e2,e3};
		Consumer <Employee> c = (obj) -> { obj.salary += 5000;
											System.out.println(obj);
										  };
      
		for(Employee e : emp) {
			e.salary += 5000;
			System.out.println(e);
		}
	}
	
}
 