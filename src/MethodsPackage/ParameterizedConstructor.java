package MethodsPackage;

class Stu1{
	int id;
	String name;
	
	Stu1(int i, String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.print("Id: " + id);
		System.out.println(" Name: " + name);
	}
}

public class ParameterizedConstructor {

	public static void main(String[] args) {
		
		Stu1 s1=new Stu1(101,"naks");
		Stu1 s2=new Stu1(102,"kavi");
		Stu1 s3=new Stu1(103,"abi");
		s1.display();
		s2.display();
		s3.display();

	}

}
