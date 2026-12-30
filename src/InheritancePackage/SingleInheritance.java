package InheritancePackage;

class Animal{   //parent class or super class
	
	void eat() {
		System.out.println("Animal is eating");
	}
}
class Dog extends Animal{  //child class
	void bark() {
		System.out.println("Dog barks");
	}

}


public class SingleInheritance {

	public static void main(String[] args) {
		
		Dog d=new Dog();   
		d.bark();
		d.eat();
	
		

	}

}
