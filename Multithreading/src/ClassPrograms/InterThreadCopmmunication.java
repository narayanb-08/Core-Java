/* Two people want to use single washhroom, but only one person can use the washroom as only one can stay inside at a time.
 If the washroom is occupied,the other persom=n must wait outside until it becomes free.
 
 Create a sharedwashroom class that maintains whether the washroom is occupied or free Use wait() and notify() to allow 
 threads to wait when washroom is occupied.
 Create two seperate threads representing two people trying to use the washroom.
 
 Print appropriate message such as: 
      - Person 1 entered the washroom...
      - person 2 waiting outside...
      - person 1 left the washroom...
      - Person 2 entered the washroom...
      - person 2 left the washroom...
      
      Ensure that only one persons enters the washroom at any given time.
 
 */

package ClassPrograms;
class Washroom {
	boolean washroomOccupied = false; // Represents wheather anyone is inside

	public synchronized void useWashroom(String user) throws InterruptedException {
		while (washroomOccupied) {  // if washroom is already 
			System.out.println(user + " waiting outside. ");
			wait();  //The curreent user goess out which means washroom is free
		}
		washroomOccupied = true;  //Washroom is occupied
		System.out.println(user + " entered the washroom...");
		Thread.sleep(10);    // 
		System.out.println(user + " left the washroom...");
		washroomOccupied = false;  // Washroom is free to use
		notify();
	}
}

public class InterThreadCopmmunication {
	public static void main(String[] args) {
		Washroom washroom = new Washroom();
		Thread user1 = new Thread(() -> {
			try {
				washroom.useWashroom("Mukesh");
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		});
		
		Thread user2 = new Thread(() -> {
			try {
				Thread.sleep(10);
				washroom.useWashroom("Nitin");
			} catch (InterruptedException e2) {
				e2.printStackTrace();
			}
		});
		user1.start();
		user2.start();
		
	}
}
