package Class_51;

public class MainThread {
	public static void main(String[] args) {
		Thread currentThread = Thread.currentThread();
		System.out.println("Current thread name is: "+currentThread.getName());
		// OR
		System.out.println("Running thread name is: "+Thread.currentThread().getName());
	}
}
