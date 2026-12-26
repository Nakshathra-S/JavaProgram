package TaskPackage;

public class CountStringsEndingWithParticularCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Apple is in red colour";
		int count = 0;
		char target = 'e';
		s = s.toLowerCase();
		String s1[] = s.split(" ");
		for(int i = 0; i < s1.length; i++) {
			char ch = s1[i].charAt(s1[i].length()-1);
			if(ch == target) {
				count++;	
			}
		}
		System.out.println("Count: " + count);

	}

}
