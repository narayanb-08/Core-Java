package com.Basic_11_Feb;

class EvenThread extends Thread{
	@Override
	public void run() {
		for(int i=2;i<=100;i+=2) {
			  System.out.println(i + " by " + Thread.currentThread().getName() + "\t");
		}
		System.out.println();
	}
}

class OddThread1 extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=100;i+=2) {
			  System.out.println(i + " by " + Thread.currentThread().getName() + "\t");
		}
		System.out.println();
	}
}
public class EvenOddThreaddemo2 {
	public static void main(String[] args) {
		EvenThread even = new EvenThread();
		OddThread1 odd = new OddThread1();
		
		even.start();
		try {
			even.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("----------------------------------------------------------------------------\n");
		
		odd.start();
	}
}
