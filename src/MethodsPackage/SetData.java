package MethodsPackage;

class student3{
	private int rollno;       //access modifier ----> public,private,protected
	private String name;
	
	public void setdata(int r, String n) {            //set
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("Roll No: " + rollno);
		System.out.println("Name: " + name);
	}
}


public class SetData {

	public static void main(String[] args) {
		
		student3 s=new student3();
		
		s.setdata(101,"naks");        
		s.display();

	}

}
