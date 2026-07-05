package com.Basic_11_Feb;
/*
  WAP in java to print odd and even numbers from 1-100 by using extends Thread class approach :
  a) Main thread should print all the even numbers
  b) Thread-0 (Child Thread) should print all the odd numbers

  Note : First It should print all the odd numbers then only even numbers 
*/
class OddThread extends Thread{
	@Override
	public void run() {
		for(int i=1;i<=100;i+=2) {
			System.out.println(i+" by "+Thread.currentThread().getName()+"\t");
		}
		System.out.println();
	}
}
public class EvenOddThreadDemo {
	public static void main(String[] args) {
		OddThread t = new OddThread();
		t.start();
		
		try {
			t.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println();
		
		for(int i=2;i<=100;i+=2) {
			System.out.println(i+" by "+Thread.currentThread().getName());
		}
	}
}
