package Class_51;


class CustomThread extends Thread{
	@Override
	public void run() {
		System.out.println("Child Thread is Running");
	}
}
public class CreatingCustomThread {
	public static void main(String[] args) {
		System.out.println("Main thread started");
		
		CustomThread custom = new CustomThread();
		//custom.start();   // Asynchronous Execution
		
		custom.run();     // Synchronous Execution
		
		System.out.println("Main thread Ended");
	}
}
