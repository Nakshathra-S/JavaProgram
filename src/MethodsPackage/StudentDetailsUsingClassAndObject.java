package MethodsPackage;

class Student1 {

    int rollNo = 101;
    String name = "Naks";
    int marks = 95;

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class StudentDetailsUsingClassAndObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student1 s1 = new Student1();

        s1.display();


	}

}
