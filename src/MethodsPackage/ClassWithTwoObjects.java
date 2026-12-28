package MethodsPackage;

class Stu3{
	int id;
	String name;
	char grade;
	
	Stu3(int i, String n, char g){
		id=i;
		name=n;
		grade=g;
	}
	
	void display() {
		System.out.println("Id: " + id);
		System.out.println("Name: " + name);
		System.out.println("Grade: " + grade);
	}
	
}



public class ClassWithTwoObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Stu3 s1=new Stu3(101,"naks",'A');
		Stu3 s2=new Stu3(102,"kavi",'B');
		
		s1.display();
		s2.display();
		

	}

}
