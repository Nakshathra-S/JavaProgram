package MethodsPackage;

class bankAccount1 {
	private double balance;
	
	public double getbalance(){    
		return balance;
	}
	public void deposite(double amount) {
		if(amount>0) {
			balance=balance+amount;
			System.out.println("Amount deposited");
		}
		else {
			System.out.println("Invalid amount");
		}
	}
	public void Withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance=balance-amount;
			System.out.println("withdraw successful");
		}
		else {
			System.out.println("Insufficient balance");
		}
	}
	
	
}

public class Encapsulation {

	public static void main(String[] args) {
		
		bankAccount1 b=new bankAccount1();
		b.deposite(10000);
		b.Withdraw(2000);
		System.out.println(b.getbalance());

	}

}
