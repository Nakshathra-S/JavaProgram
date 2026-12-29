package MethodsPackage;

class student4 {
	private int age;
	
	public void setAge(int age) {
		this.age=age;        //defines the private age 
	}
	public int getAge() {
		return age;
	}
}

public class GetterAndSetter {

	public static void main(String[] args) {
		
		student4 s=new student4();
		s.setAge(20);
		System.out.println(s.getAge());
		

	}

}
