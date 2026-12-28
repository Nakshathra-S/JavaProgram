package MethodsPackage;

class Car{
	String colour ="White";   //properties(variables)
	int speed=0;
	
	void accelerate() {  //behaviour(methods)
		speed=speed+20;
	}
	void brake() {    // behaviour
		speed=0;
	}
	void display() {
		System.out.println("Colour: " + colour);
		System.out.println("Speed: " + speed);
	}	
}
public class ClassAndObjectExample {
	public static void main(String[] args) {
	
		Car c1=new Car();  //object
		
		c1.display();
		c1.accelerate();
		c1.display();
		c1.brake();
		c1.display();
	}

}
