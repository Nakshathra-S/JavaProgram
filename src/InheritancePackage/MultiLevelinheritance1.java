package InheritancePackage;

class A{
	int one=1;
}
class B extends A{
	int two=2;
}
class C extends B{
	int three=3;
}

public class MultiLevelinheritance1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		C c1=new C();
		System.out.println(c1.three);

	}

}
