package MethodsPackage;

class Student2 {
    String name;
    int age;

    Student2() {        // Default Constructor
        name = "naks";
        age = 20;
    }
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class DefaultConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Student2 s1 = new Student2();  

	     s1.display();

	}

}
