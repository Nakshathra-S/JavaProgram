package MethodsPackage;

class BankAccount {

    int accountNumber;
    String accountHolder;
    double balance;

    BankAccount(int accNo, String name, double bal) {
        accountNumber = accNo;
        accountHolder = name;
        balance = bal;
    }
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }
    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    void displayBalance() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
    }
}

public class BackAccountUsingClassAndObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankAccount b1 = new BankAccount(101, "Naks", 5000);
        b1.displayBalance();
        b1.deposit(2000);
        b1.withdraw(1000);
        b1.displayBalance();

	}

}
