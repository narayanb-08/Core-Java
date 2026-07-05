package com.Basic_11_Feb;
/*
Q1) Which method is used to start a thread?
A) run()
B) start()
C) init()
D) execute()

Ans: B) start()
-------------------------------------------------------------------------------------------------------------------------
Q2) Which interface must be implemented to create a thread by implementing an interface?
A) Thread
B) Runnable
C) Comparable
D) Comparator

Ans: B) Runnable
-------------------------------------------------------------------------------------------------------------------------
Q3) What will happen if run() is called directly instead of start() on a thread?
A) A new thread is started
B) Compiler error
C) run() method executes in the current thread
D) Runtime exception is thrown

Ans: C) run() method executes in the current thread
-------------------------------------------------------------------------------------------------------------------------
Q4) What happens when the Thread.sleep() method is invoked on a thread?
A) The thread releases all locks
B) The thread goes into infinite waiting state
C) The thread pauses execution for a specified time
D) The thread is destroyed

Ans:  C) The thread pauses execution for a specified time
-------------------------------------------------------------------------------------------------------------------------
Q5) Which exception must be handled when using Thread.sleep()?
A) InterruptedException
B) IOException
C) TimeoutException
D) IllegalStateException

Ans:  A) InterruptedException
-------------------------------------------------------------------------------------------------------------------------
Q6) What is the output of this code, A new thread will be created or not?
    public class MyThread extends Thread 
    {
    public void run() 
    {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) 
    {
        MyThread t = new MyThread();
        t.run(); 
    }
}

Ans:   Thread is running    ------ No new Thread is created.
-------------------------------------------------------------------------------------------------------------------------

Q7) What is the output of the following code :
class Test extends Thread 
    {
    public void run() 
    {
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) 
    {
        Test t1 = new Test();
        t1.setName("MyThread");
        t1.start();
    }
}
Ans:   MyThread
-------------------------------------------------------------------------------------------------------------------------
Q8) What is the output of the following code :
public class Test 
{
    public static void main(String[] args) 
    {
        Thread t = new Thread()
	{
	   @Override
	   public void run()
	   {
	      try
	      {
	        for(int i=1; i<=10; i++)
	        {
	          System.out.println("i value is :"+i);
	          Thread.sleep(1000);
	        }
	      }
	      catch(InterruptedException e)
	      {
	         e.printStackTrace();
	      }
	   }
	};

        t.start();
        t.interrupt();
    }
}
Ans: i value is :1
     java.lang.InterruptedException: sleep interrupted
--------------------------------------------------------------------------------------------------------------
Q9) What is the output of the following code :
public class Test 
{
    public static void main(String[] args) 
    {
        Thread t = new Thread()
	{
	   @Override
	   public void run()
	   {
	      
	        for(int i=1; i<=10; i++)
	        {
	          System.out.println("i value is :"+i);
	          try
		  {
		    Thread.sleep(1000);
		  }
		  catch(InterruptedException e)
		  {
		     System.out.println("Thread is interrupted");
		  }
	        }
	      
	   }
	};

        t.start();
        t.interrupt();
    }
}
Ans: 
 i value is :1
Thread is interrupted
i value is :2
i value is :3
i value is :4
i value is :5
i value is :6
i value is :7
i value is :8
i value is :9
i value is :10

-----------------------------------------------------------------------------------------------------------
Q10) What is the output of the following code :
 
public class Test 
{
    public static void main(String[] args) 
    {
        Thread t = new Thread()
	{
	   @Override
	   public void run()
	   {	      
	        for(int i=1; i<=10; i++)
	        {
	          System.out.println("i value is :"+i);
	          try
		  {
		    Thread.sleep(1000);
		  }
		  catch(InterruptedException e)
		  {
		     System.out.println("Thread is interrupted");
		     Thread.currentThread().interrupt();
		  }
	        }
	   }
	};
        t.start();
        t.interrupt();
    }
}
Ans:
	i value is :1
	Thread is interrupted
	i value is :2
	Thread is interrupted
	i value is :3
	Thread is interrupted
	i value is :4
	Thread is interrupted
	i value is :5
	Thread is interrupted
	i value is :6
	Thread is interrupted
	i value is :7
	Thread is interrupted
	i value is :8
	Thread is interrupted
	i value is :9
	Thread is interrupted
	i value is :10
	Thread is interrupted
-------------------------------------------------------------------------------
Q11) In this program run method will be executed or not ?
class MyRunnable implements Runnable 
{
    public void run() 
    {
        System.out.println("Running");
    }

    public static void main(String[] args) 
    {
        Thread t = new Thread();
        t.start();
    }
}
Ans:  	No, the run() method will NOT be executed.
-------------------------------------------------------------------------------------------------------
Q12) What is the default name of the main thread in Java?
A) MainThread
B) Primary
C) Thread-0
D) main
Ans: D) main
-------------------------------------------------------------------------------------------------------
Q13) Which method tells if a thread is alive or has finished execution?
A) isFinished()
B) isCompleted()
C) isAlive()
D) getState()
Ans:      C) isAlive()
// ---------------------------------------------------------------------------------------------------
Q14) What is the output of this code 
public class Test extends Thread 
{
    public void run()
    {
        for (int i = 0; i < 3; i++) 
	{
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) 
    {
        Test t1 = new Test();
        Test t2 = new Test();
        t1.start();
        t2.start();
    }
}

A) 0 1 2 3 0 1 2 3 4 5 45
B) 0 1 2
C) 0 0 1 1 2 2 3 3 4 4 5 5
D) Output is Un-Predictable

Ans:   D) Output is Un-Predictable
----------------------------------------------------------------------------------------------
Q15) What happens if you try to call start() on the same thread instance more than once?
Thread t = new Thread();
t.start();
t.start();
A) The thread restarts successfully
B) It runs twice in parallel
C) It throws an IllegalThreadStateException
D) It is ignored silently

Ans:   C) It throws an IllegalThreadStateException
----------------------------------------------------------------------------------------------------------------------------
Q16) Which of the following is a valid way to "restart" a thread's logic after it finishes?
A) Call start() again on the same thread
B) Call run() again
C) Create a new Thread instance and start it
D) Use Thread.reset()

Ans:  C) Create a new Thread instance and start it
-------------------------------------------------------------------------------------------------------------------------
Q17) What does the isAlive() method return?
A) Whether the thread object is valid
B) Whether the thread has started and not yet died
C) Whether the thread was created successfully
D) Whether the thread is paused

Ans:   B) Whether the thread has started and not yet died
------------------------------------------------------------------------------------------------------------
Q18) What is the output of the following code 
class MyThread extends Thread 
{
    public void run() 
    {
        System.out.println("Running");
    }
}
public class Test 
{
    public static void main(String[] args)
    {
        MyThread t = new MyThread();
        System.out.println(t.isAlive());
        t.start();
        System.out.println(t.isAlive());
    }
}
Ans:  false
	  true
      Running
--------------------------------------------------------------------------------------------------------------      
Q19) Which thread’s name is returned by Thread.currentThread().getName()?
A) The main thread’s name
B) The thread object on which currentThread() is called
C) The thread currently executing the code
D) None of the above
Ans: C) The thread currently executing the code
-------------------------------------------------------------------------------------------------------------------------
Q20) What is the purpose of the setName() method in the Thread class?
A) To start the thread with a specific name
B) To assign a name to the thread
C) To stop the thread
D) To pause the thread 
Ans:       B) To assign a name to the thread
*/

class MyThread extends Thread 
{
    public void run() 
    {
        System.out.println("Running");
    }
}
public class Test 
{
    public static void main(String[] args)
    {
        MyThread t = new MyThread();
        System.out.println(t.isAlive());
        t.start();
        System.out.println(t.isAlive());
    }
}