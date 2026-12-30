package InheritancePackage;

class Dad{
	int money=2000;
	void showMoney() {
		System.out.println("Dad has Rs: " + money);
	}
}
class Son extends Dad{
	void useMoney() {
		System.out.println("Son is using the money");
	}
}

public class SingleInheritance1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Son s=new Son();
		s.showMoney();
		s.useMoney();	
	}

}
