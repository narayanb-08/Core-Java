package Collection_28_Nov;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class Employee implements Comparator<Employee>{
	private int id;
	private String name;
	private double salary;
	public Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}
	

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	@Override
	public int compare(Employee o1, Employee o2) {
		
		return Double.compare(o1.getSalary(), o2.getSalary());
	}
	public static void main(String[] args) {
		ArrayList<Employee> al = new ArrayList<Employee>();
		al.add(new Employee( 1,"Nitin",5000));
		al.add(new Employee(6,"Karan",900));
		al.add(new Employee(3,"Ramesh",3000));
		al.add(new Employee(5,"Arjun",9000));
		al.add(new Employee(2,"Omkar",500));
		al.add(new Employee(4,"Mayur",1000));
		
	}



	
}
