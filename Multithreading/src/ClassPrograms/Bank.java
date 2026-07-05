package ClassPrograms;

class BankAccount1 extends Thread{
	long accNum;
	String accHolderName;
	double balance;
	public BankAccount1(long accNum, String accHolderName, double balance) {
		super();
		this.accNum = accNum;
		this.accHolderName = accHolderName;
		this.balance = balance;
	}
	
	public long getAccNum() {
		return accNum;
	}
	public void setAccNum(long accNum) {
		this.accNum = accNum;
	}
	public String getAccHolderName() {
		return accHolderName;
	}
	public void setAccHolderName(String accHolderName) {
		this.accHolderName = accHolderName;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	
	public synchronized void deposit(double amount) {
		balance += amount;
		System.out.println("Deposited balance is: "+balance);
	}
	public synchronized void withdraw(double amount) {
		balance -= amount;
		System.out.println("Balance after withdraw: "+balance);
	}
	public double checkBalance() {
		return balance;
	}
}

class CustomThread extends Thread{
	BankAccount1 acc;
	double amt;
	public CustomThread(BankAccount1 acc, double amt) {
		super();
		this.acc = acc;
		this.amt = amt;
	}
	public BankAccount1 getAcc() {
		return acc;
	}
	public double getAmt() {
		return amt;
	}
	@Override
	public void run() {
		acc.deposit(amt);
	}
}
public class Bank {
	public static void main(String[]args) {
		BankAccount1 b1 = new BankAccount1(36409821432L, "Narayan",500);
		
		CustomThread c1 = new CustomThread(b1, 200);
		CustomThread c2 = new CustomThread(b1, 300);
		CustomThread c3 = new CustomThread(b1, 500);
		c1.start();
		c2.start();
		c3.start();
		try {
			c1.join();
			c2.join();
			c3.join();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		

	}
}
