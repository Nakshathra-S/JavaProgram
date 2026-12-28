package MethodsPackage;

public class PalindromeUsingMethod {
	static boolean palindrome(int n) {
		int original=n;
		int rev=0;
		while(n>0) {
			
			int digits=n%10;
			rev=rev*10+digits;
			n=n/10;	
		}
		return rev==original;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 121;

	    if (palindrome(n)) {
	        System.out.println("Palindrome");
	    } else {
	        System.out.println("Not Palindrome");
	    }
		
	}

}
