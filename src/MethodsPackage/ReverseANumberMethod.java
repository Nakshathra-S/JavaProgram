package MethodsPackage;

public class ReverseANumberMethod {
	
	static int reverse(int n) {
		int rev=0;
		while(n>0) {
			
			int digits=n%10;
			rev=rev*10+digits;
			n=n/10;	
		}
		return rev;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(reverse(1234));

	}

}
