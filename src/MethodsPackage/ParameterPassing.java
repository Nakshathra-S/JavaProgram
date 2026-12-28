package MethodsPackage;

public class ParameterPassing {
	static void increment(int x) {
		x++;                      //x=11
		System.out.println(x);    //x=11
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10, b=15;
		increment(a);             // a value copied to x (x=10) and a remains same a=10
		System.out.println(a);    //a=10
		
		

	}

}
