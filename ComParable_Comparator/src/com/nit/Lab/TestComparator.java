package com.nit.Lab;

import java.util.Arrays;
import java.util.Comparator;

public class TestComparator {
	 public static void main(String[] args) {
	       Product[] products = {
	               new Product(104, "Hp", 50000),
	               new Product(101, "Dell", 70000),
	               new Product(103, "Lenovo", 30000),
	               new Product(102, "Asus", 70000),
	               };
	       Arrays.sort(products);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       Comparator<Product> sortByPriceASC =
	               (t1, t2) -> Double.compare(t1.getPrice(), t2.getPrice());
	       
	       System.out.println("\nSorting by price(ASC) :");
	       Arrays.sort(products,sortByPriceASC);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       Comparator<Product> sortByPriceDSC =
	               (t1, t2) -> -Double.compare(t1.getPrice(), t2.getPrice());
	       System.out.println("\nSorting by price(DSC) :");
	       Arrays.sort(products,sortByPriceDSC);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       Comparator<Product> sortByPriceDSC_02 =
	               (t1, t2) -> Double.compare(t2.getPrice(), t1.getPrice());
	       System.out.println("\nSorting by price(DSC) :");
	       Arrays.sort(products,sortByPriceDSC_02);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       Comparator<Product> sortByPriceDSC_rev = sortByPriceASC.reversed();
	       System.out.println("\nSorting by price(DSC) :");
	       Arrays.sort(products,sortByPriceDSC_rev);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       
	       Comparator<Product> sortByPrice_Name =
	               sortByPriceDSC_rev.
	               thenComparing((o1, o2) -> o1.getName().compareTo(o2.getName()));
	       System.out.println("\nSorting by price(DSC) and Name :");
	       Arrays.sort(products,sortByPrice_Name);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       Comparator<Product> sortByPrice_Name_02 =
	               sortByPriceDSC_rev.
	               thenComparing(Comparator.comparing(obj -> obj.getName()));
	       System.out.println("\nSorting by price(DSC) and Name :");
	       Arrays.sort(products,sortByPrice_Name_02);
	       for (Product p : products) {
	           System.out.println(p);
	       }
	       
	       /*
	       //Comparator chaining :
	       Comparator<Product> chainned = Comparator.comparing(obj -> obj.getId());
	       Comparator<Product> thenCom = chainned.reversed().
	               thenComparing(Comparator.comparing(p -> p.getName()));
	       
	       //String channing
	       String str = "hello";
	       String upperCase = str.toUpperCase().concat(" World").toUpperCase();
	       System.out.println(upperCase);
	       */


	   }
	}



/*
* interface Comparable<T> {
* public abstract int compareTo(T t)
* }
* Use : Natural Sorting [Universal accepted/used sorting order]
* Example: Student : rollNo
* Employee : emplId
* Products : productId/Price(Asc)
*
*/

/*
* interface Comparator<T> {
* public abstract int compare(T t2, T t2)
* }
* Use : Custom sorting [Based on requirement ]
* Example : Student : Name sorting, mark sorting
* Employee : name sort, salary sort, yoe sort
* Product :
*
*/
class Product implements Comparable<Product>{
   private int id;
   private String name;
   private double price;

   public Product(int id, String name, double price) {
       super();
       this.id = id;
       this.name = name;
       this.price = price;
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

   public double getPrice() {
       return price;
   }

   public void setPrice(double price) {
       this.price = price;
   }

   @Override
   public String toString() {
       return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
   }

   @Override
   public int compareTo(Product other) {
       return Integer.compare(this.id, other.id);
       // 0 no changes
       // +ve right
       // -ve left
   }

}
