package InheritancePackage;

class Person{
	String name;
	int age;
	Person(String name, int age){
		this.name=name;
		this.age=age;
	}
}
class employee2 extends Person{
	int empid;
	double salary;
	
	employee2(String name, int age, int empid, double salary){
		super(name,age);            //super keyword used to call the parent class constructor
		this.empid=empid;
		this.salary=salary;
	}
}
class Manager extends employee2{
	String dept;
	
	Manager(String name, int age, int empid, double salary, String dept){
		super(name,age,empid,salary);
		this.dept=dept;
	}	
	void display() {
		System.out.println("Name: " +name);
		System.out.println("Age: " +age);
		System.out.println("Emp id: " +empid);
		System.out.println("Salary: " +salary);
		System.out.println("Dept: " +dept);
	}
}

public class RealTime_Inheritance {

	public static void main(String[] args) {
		
		Manager m=new Manager("naks",20,27,50000,"Testing");
		
		m.display();
	}

}
