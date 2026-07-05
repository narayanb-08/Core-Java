// The Thread is in the new state 

package ClassPrograms;
class DeliveryTask extends Thread{
	public void run() {
		System.out.println("Delivering package...");
	}
}
public class NewStateExample {
	public static void main(String[] args) {
		DeliveryTask t = new DeliveryTask();
		System.out.println("Thread State: "+t.getState());
	}
}
