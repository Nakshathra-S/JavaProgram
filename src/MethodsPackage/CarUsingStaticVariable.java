package MethodsPackage;

class car2{
	String brand;
	String model;
	static int wheels =4;
	
	car2(String brand, String model){
		this.brand=brand;
		this.model=model;
	}
	
	void display() {
		System.out.println("Brand: " + brand);
		System.out.println("Model: " + model);
		System.out.println("Wheels: " + wheels);
	}
}

public class CarUsingStaticVariable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		car2 c=new car2("Audi" , "latest");
		c.display();
		

	}

}
