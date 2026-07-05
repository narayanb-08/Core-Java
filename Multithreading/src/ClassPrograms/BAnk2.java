package ClassPrograms;

class BankAccount{
	private int balance= 0;
	private synchronized void deposit(int amount) {
		balance = balance+amount;
		System.out.println("Thread depositing amount: "+Thread.currentThread().getName());
		System.out.println("Balance updated . Nea balance: "+balance);
	}
}
public class BAnk2 {
public static void main(String[] args) {
	BankAccount b1 = new BankAccount();
	
}
}
