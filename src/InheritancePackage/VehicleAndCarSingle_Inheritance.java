package InheritancePackage;

class vehicle{
	String brand="audi";
	int speed=0;
	
	void start() {
		speed=20;
		System.out.println("Car starts");
	}
}

class car3 extends vehicle{
	String model="latest";
	void display() {
		System.out.println("Brand: " + brand);
		System.out.println("Speed: " + speed );
		System.out.println("model: " + model);
	}
}

public class VehicleAndCarSingle_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		car3 c1=new car3();
		c1.start();
		c1.display();
	}

}
