package MethodsPackage;

class Employee2 {
    int employeeId;
    String name;
    double salary;

    Employee2(int id, String n, double sal) {  // Parameterized Constructor
        employeeId = id;
        name = n;
        salary = sal;
    }
    void display() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

public class ParameterizedConstructorEmployeDetails {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		  Employee2 e1 = new Employee2(101, "Naks", 25000);
	      Employee2 e2 = new Employee2(102, "Kavi", 50000);
	        e1.display();
	   
	        e2.display();

	}

}
