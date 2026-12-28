package MethodsPackage;

class Students{
	int id;
	String name;
	Students(){           //Constructor || class name = constructor name 
		id = 101;
		name="naks";
		System.out.println("Constructor called");
	}
	
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class Constructor {

	public static void main(String[] args) {
		
		Students s1=new Students();
		s1.display();
	
	}

}
