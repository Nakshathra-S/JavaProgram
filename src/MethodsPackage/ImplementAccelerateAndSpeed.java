package MethodsPackage;

class car1{
	String colour="White";
	int speed=0;
	
	void Accelerate() {
		speed=speed+30;
	}
	void Brake(){
		speed=0;
	}
	void display(){
		System.out.println("Colour: " + colour);
		System.out.println("Speed: " + speed);
	}
}


public class ImplementAccelerateAndSpeed {

	public static void main(String[] args) {
		
		car1 c=new car1();
		c.display();
		c.Accelerate();
		c.display();
		c.Brake();
		c.display();
	}

}
