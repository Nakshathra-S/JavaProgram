package Stringpackages;

public class VowelReplaceUsingReplaceAll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s="Hello Java";
		
		String result=s.replaceAll("[AEIOUaeiou]", "\\$");
		System.out.println(result);

	}

}
