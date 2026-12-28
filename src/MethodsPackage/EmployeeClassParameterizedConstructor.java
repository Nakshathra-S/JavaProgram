package MethodsPackage;

class Employee{
	int id;
	String name;
	String dept;
	
	Employee(int i, String a, String d){
		id=i;
		name=a;
		dept=d;
	}
	
	
	void display() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Department: " + dept);
	}
}

public class EmployeeClassParameterizedConstructor {

	public static void main(String[] args) {
		
		Employee e = new Employee(101,"Naks","Testing");
		Employee e1 = new Employee(102,"Kavi","Development");
		e.display();
		e1.display();
		

	}

}
