package MethodsPackage;

class student5{
	int rollNo;
	String name;
	static String college="Kite";    //static variable
	
	student5(int rollNo, String name){   //constructor
		this.rollNo=rollNo;
		this.name=name;
	}
	void display() {
		System.out.println("Roll No:" + rollNo);
		System.out.println("Name:" + name);
		System.out.println("College: " + college);
	}
}

public class StaticMembers {

	public static void main(String[] args) {
	
		student5 s1=new student5(101,"naks");
		student5 s2=new student5(102,"kavi");
		
		s1.display();
		s2.display();
	}

}
