package com.MultiThreading_12_Feb;

/*
class Test1 extends Thread{
	public void run() {
		for(int i=0;i<=20;i++) {
			System.out.println("hello Welcome here..."+i);
		}
	}
}
public class Test {
	public static void main(String[] args) {
		Test1 t = new Test1();
		t.start();
		t.start();
	}
}      //  Exception in thread "main" java.lang.IllegalThreadStateException

*/

/*
class Test{
	public static void main(String[] args) {
		Thread t = Thread.currentThread();
		System.out.println(t);
		System.out.println("Name of thread: "+t.getName());
		System.out.println("Id of thread: "+t.getId());
	}
}
//    Thread[#1,main,5,main]
//      Name of thread: main
//      Id of thread: 1 
*/

/*
class Test{
	public static void main(String[] args) {
		new Thread() {
			public void run() {
				System.out.println("task one");
			}
		}.start();
		
		new Thread() {
			public void run() {
				System.out.println("task two");
			}
		}.start();
	}
}
//  task one
//  task two
*/
/*
class Test {
	public static void main(String[] args) {
		Runnable r1 = new Runnable() {
			@Override
			public void run() {
				System.out.println("task one");
			}
		};
		
		Runnable r2 = new Runnable() {
			@Override
			public void run() {
				System.out.println("task two");
			}
		};
		Thread t1 = new Thread(r1);
		Thread t2 = new Thread(r2);
		
		t1.start();
		t2.start();
	}
}
//     task one
//     task two
*/

/*
class SimpleThread extends Thread{
	public SimpleThread(String str) {
		super(str);
	}
	public void run() {
		for(int i=0;i<10;i++){
			System.out.println(i+" "+getName());
			try {
				sleep((int)(Math.random()*1000));
			}
			catch (InterruptedException e) {
				System.out.println("DONE! "+getName());
			}
		}
	}
}
class Test{
	public static void main(String[] args) {
		new SimpleThread("J2EE").start();
		new SimpleThread("J2ME").start();
	}
}

// 		Sometimes J2EE prints first.
//		Sometimes J2ME prints first.
*/

/*
class Prime extends Thread{
	public void run() {
		try {
			for(int i=1;i<=10;i++) {
				if(i==2||i==3||i==5||i==7) {
					System.out.println("Prime No.= "+i);
				}
				Thread.sleep(500);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

class NotPrime extends Thread{
	public void run() {
		try{
		for(int i=1;i<=10;i++){
			if(i==4||i==6||i==8||i==9||i==10){
				System.out.println ("Non-Prime No.= "+i);
			}
			Thread.sleep(500);
		}
	}catch (Exception e){}
	}
}
class Test{
	public static void main(String[] args) {
		new Prime().start();
		new NotPrime().start();
	}
}
*/

/*
public class Test extends Thread
{
	static Thread t;
	public static void main(String [] args)
	{
		try
		{
			t=new Thread(new Test(),"Ravi");
			t.start();
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
	}
	public void run()
	{
		for(int i=1; i<5; i++)
		{
			try
			{
				System.out.print(Thread.currentThread().getName()+"");
				t.start();
			}
			catch (Exception e)
			{
				System.out.println(" will not botther about but "+e+" happened "+i+" times");
			}
		}
	}
}
//Ravi will not botther about but java.lang.IllegalThreadStateException happened 1 times
//Ravi will not botther about but java.lang.IllegalThreadStateException happened 2 times
//Ravi will not botther about but java.lang.IllegalThreadStateException happened 3 times
//Ravi will not botther about but java.lang.IllegalThreadStateException happened 4 times
*/

/*
class Test 
{
	public static void main(String[] args) 
	{		
		try
		{
			Horse h = new Horse();
			Thread t1= new Thread(h,"MyHorse");
			Thread t2= new Thread(h,"YourHorse");
			new Test().go(t2);
			t1.start(); t2.start();
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
	}
		void go(Thread t)
		{
			t.start();
		}		
	
	
}
class Horse implements Runnable
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName()+" ");
	}
}
*/

/*
class Test 
{
	public static void main(String[] args) 
	{
		try
		{
			Horse h = new Horse();
			Thread t1= new Thread(h,"MyHorse");
			Thread t2= new Thread(h,"YourHorse");
			new Test().go(t2);
			t1.start(); t2.start();
		}
		catch (Exception e)
		{
			System.out.println(e);
		}
	}
	
		void go(Thread t)
		{
			t.start();
		}
	
	
}
class Horse implements Runnable
{
	public void run()
	{
		System.out.println(Thread.currentThread().getName()+" ");
	}
}
*/

class Parrot implements Runnable{
	public void run(){
		System.out.println(Thread.currentThread().getName()+" ");
	}
}
class Test{
	static Parrot p;

	static { p=new Parrot();}

	{Thread t1= new Thread(p,"Peacock"); t1.start();}

	public static void main(String [] args)
	{
		new Test();

		new Thread( new Runnable(){
			public void run(){
				;
			}
		},"Koyal").start();

		new Thread(new Parrot(),"Parrot").start();
	}
	

	{
	  Thread t2 = new Thread(p,"Sparrow");t2.start();
	}

	}
