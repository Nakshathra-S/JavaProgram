package MethodsPackage;

class stu7{
	static String college="kite";
	
	static void displayCollege() {     //static method
		System.out.println(college);
	}
}

public class StaticMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(stu7.college);
		stu7.displayCollege();

	}

}
