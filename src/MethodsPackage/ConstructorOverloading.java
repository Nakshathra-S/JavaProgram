package MethodsPackage;

class Stu2{
	int id;
	String name;
	int marks;
	
	Stu2(){
		id=0;
		name="Unknown";
		marks=0;
	}
	Stu2(int i, String n){
		id=i;
		name=n;
		marks=0;
	}
	Stu2(int i, String n, int m){
		id=i;
		name=n;
		marks=m;
	}
	void display() {
		System.out.println("Id: " + id );
		System.out.println("Name: " + name );
		System.out.println("Marks: " + marks );
		System.out.println();
		
	}
}

public class ConstructorOverloading {

	public static void main(String[] args) {
	
		Stu2 s1=new Stu2();
		Stu2 s2=new Stu2(102,"kavi");
		Stu2 s3=new Stu2(103,"abi",50);
		s1.display();
		s2.display();
		s3.display();

	}

}
