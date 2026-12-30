package InheritancePackage;

class Person1{
	String name;
	int age;
	Person1(String name,int age){
		this.name=name;
		this.age=age;
	}
}
class student7 extends Person1{
	int rollNo;
	int marks;
	
	student7(String name,int age,int rollNo,int marks) {
		super(name,age);
		this.rollNo=rollNo;
		this.marks=marks;
	}
	
	void display() {
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Roll No: " + rollNo);
		System.out.println("Marks: " + marks);

		}
}

public class SingleInheritance_ParentStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		student7 s=new student7("naks",20,101,95);
		s.display();

	}

}
