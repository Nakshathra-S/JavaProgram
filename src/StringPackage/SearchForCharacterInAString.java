package StringPackage;

public class SearchForCharacterInAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="Hello";
		
		char ch='l';
		
		boolean found = false;
		
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==ch) {
				found=true;
				break;
			}
		}
		if(found==true) {
			System.out.println("Found");
		}
		else {
			System.out.println("Not found");
		}
		

	}

}
