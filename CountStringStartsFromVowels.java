package TaskPackage;

public class CountStringStartsFromVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Apple is in red colour";
		int count = 0;
		s = s.toLowerCase();
		String s1[] = s.split(" ");
		for(int i = 0; i < s1.length; i++) {
			char ch = s1[i].charAt(0);
			if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;	
			}
		}
		System.out.println("Count: " + count);
	}

}
