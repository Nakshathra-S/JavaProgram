package Stringpackages;

public class StringaPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="MADAM";
		String temp=s;
		String rev="";
		System.out.println("original: " + s);
		
		for(int i=s.length()-1;i>=0;i--) {
			rev+=s.charAt(i);
	
		}
		
		if(temp.equals(rev)) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}

	}

}
