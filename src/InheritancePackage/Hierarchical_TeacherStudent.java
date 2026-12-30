package InheritancePackage;

class Person2 {
    String name;
    int age;

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student8 extends Person2 {
    int rollNo;

    void displayStudent() {
        displayPerson();
        System.out.println("Roll No: " + rollNo);
    }
}

class Teacher1 extends Person2 {
    String subject;

    void displayTeacher() {
        displayPerson();
        System.out.println("Subject: " + subject);
    }
}

public class Hierarchical_TeacherStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Student8 s = new Student8();
	        s.name = "Naks";
	        s.age = 20;
	        s.rollNo = 101;
	        s.displayStudent();

	        Teacher1 t = new Teacher1();
	        t.name = "kavi";
	        t.age = 35;
	        t.subject = "Java";
	        
	        t.displayTeacher();

	}

}
