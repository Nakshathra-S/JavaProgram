package Stringpackages;

public class CapitalizeFirstAndLast {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="hello world";
		String res = "";
		
		for(int i=0;i<s.length();i++) {
			char ch = s.charAt(i);
			if(i == 0 || i == s.length()-1) {
				res += Character.toUpperCase(ch);
			}
			else {
				res += ch;
			}
		}
		System.out.println(res);
		
		
		
		
		

	}

}
