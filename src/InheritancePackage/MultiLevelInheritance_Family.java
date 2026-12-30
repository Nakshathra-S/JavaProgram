package InheritancePackage;

class grandfather{
	int house=1;
	void displayhouse() {
		System.out.println("House:" + house);
	}
}
class father extends grandfather{
	int car=2;
	void displayCar() {
		System.out.println("Car: " + car);
	}
}
class son extends father{
	int bike=3;
	void displaybike() {
		System.out.println("Bike: " + bike);
	}
}

public class MultiLevelInheritance_Family {
	
	public static void main(String[] args) {
	
		son s1=new son();
		s1.displayhouse();
		s1.displayCar();
		s1.displaybike();

		
	}

}
