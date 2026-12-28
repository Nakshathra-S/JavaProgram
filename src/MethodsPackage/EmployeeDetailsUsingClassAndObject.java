package MethodsPackage;

class employee1 {

    int eId;
    String eName;
    double salary;

    void display() {
        System.out.println("Employee ID: " + eId);
        System.out.println("Employee Name: " + eName);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeDetailsUsingClassAndObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
			employee1 e1 = new employee1();
	        e1.eId = 101;
	        e1.eName = "naks";
	        e1.salary = 25000;
	        e1.display();

	        employee1 e2 = new employee1();
	        e2.eId = 102;
	        e2.eName = "kavi";
	        e2.salary = 30000;
	        e2.display();


	}

}
