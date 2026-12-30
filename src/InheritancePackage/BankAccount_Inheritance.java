package InheritancePackage;

class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayAccount() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(int accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);

        this.interestRate = interestRate;
    }

    void displayDetails() {
        displayAccount();
        System.out.println("Interest Rate: " + interestRate);
    }
}
public class BankAccount_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SavingsAccount s = new SavingsAccount(12345, 50000, 7.5);

        s.displayDetails();

	}

}
