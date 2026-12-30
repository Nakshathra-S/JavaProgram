package InheritancePackage;

class Animall{
	void eat() {
		System.out.println("Eating");
	}
	
}
class dogg extends Animall{
	void bark() {
		System.out.println("dog barks");
	}
}
class puppy extends dogg{
	void weep() {
		System.out.println("puppy weeps");
	}
	
}

public class MultiLevelinheritance {

	public static void main(String[] args) {
		
		puppy p=new puppy();
		p.eat();
		p.bark();
		p.weep();

	}

}
