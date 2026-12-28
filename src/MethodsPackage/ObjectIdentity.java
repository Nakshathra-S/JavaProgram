package MethodsPackage;

class Student{
	int id;
	String name;
}
public class ObjectIdentity {

	public static void main(String[] args) {
		
		
		Student s1=new Student();
		Student s2=new Student();
		s1.id=101;
		s2.name="naks";
		s2.id=101;
		s2.name="naks";
		
		System.out.println(s1==s2); // both are diff objects so false so uniquely identified

	}

}
