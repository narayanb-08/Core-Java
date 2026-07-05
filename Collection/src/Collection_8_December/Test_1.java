package Collection_8_December;
// Create an arrayList and store any 10 different types of objects.


import java.util.ArrayList;
import java.util.Collection;
class Student{}
public class Test_1 {
	public static void main(String[] args){
		Collection<Object> al = new ArrayList<Object>();
		al.add("Nitin");
		al.add(1000);      // PTV ---> WCO  --- AutoBoxing
		al.add("Shyam");
		al.add(new Student());
		al.add(324);
		al.add(true);
		al.add("Ram");
		al.add('J');
		al.add(100.98F);
		al.add("Ajay");
		
		System.out.println(al);
	}
}
