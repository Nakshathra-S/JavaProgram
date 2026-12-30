package InheritancePackage;

class Animal2{
	void eat() {
		System.out.println("Animal eats");
	}
}
class dog2 extends Animal2{
	void bark() {
		System.out.println("Dog barks");
	}
}
class Cat extends Animal2{
	void meow() {
		System.out.println("Cat meows");
	}
}
class puppy1 extends dog2{
	void weep() {
		System.out.println("puppy weeps");
	}	
}

public class Hybrid_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		puppy1 p=new puppy1();
		p.eat();
		p.bark();
		p.weep();
		
		Cat c=new Cat();
		c.eat();
		c.meow();
		

	}

}
