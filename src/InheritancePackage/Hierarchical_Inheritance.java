package InheritancePackage;

class Animal1{
	void eat() {
		System.out.println("Animal Eats");
	}
}

class dog1 extends  Animal1{
	void bark() {
		System.out.println("dog barks");
	}
}
class cat extends Animal1{
	void meow() {
		System.out.println("cat meows");
	}
}



public class Hierarchical_Inheritance {

	public static void main(String[] args) {
		
		dog1 d=new dog1();
		d.eat();
		d.bark();
		
		cat c=new cat();
		c.eat();
		c.meow();
		
		
	

	}

}
