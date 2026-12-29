package MethodsPackage;

class employee2{
	int empid;
	String ename;
	static String companyname="Amazon";
	
	employee2(int empid, String ename){
		this.empid=empid;
		this.ename=ename;
	}		
	void displayCompany() {
		System.out.println("Employee id: " + empid);
		System.out.println("Employee Name: " + ename);
		System.out.println("Company Name: " + companyname);		
	}
}

public class EmployeeUsingStatic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		employee2 e1=new employee2(101,"naks");
		employee2 e2=new employee2(102,"kavi");
		
		e1.displayCompany();
		e2.displayCompany();

	}

}
