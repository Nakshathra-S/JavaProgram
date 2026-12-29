package MethodsPackage;

class Bank{
	  static String bankname = "SBI";
	  String accountholder;
	  
	  Bank(String accountholder){
		  this.accountholder=accountholder;
	  }
	  
	  void display() {
		  System.out.println("Bank name: " + bankname);
		  System.out.println("Account Holder: " + accountholder);
	  }
}

public class BankUsingStaticMethodAndstaticVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bank b=new Bank("naks");
		Bank b1=new Bank("kavi");
		
		b.display();
		b1.display();

	}

}
