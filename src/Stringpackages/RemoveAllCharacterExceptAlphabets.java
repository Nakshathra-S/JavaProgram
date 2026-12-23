package Stringpackages;

public class RemoveAllCharacterExceptAlphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Hello@123World";
		s = s.replaceAll("[^a-zA-Z]", "");
		
		System.out.println(s);

	}

}
