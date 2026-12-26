package TaskPackage;

public class CountPalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "madam apple level hello malayalam";
		String s1[] = s.split(" ");
		int count = 0;

		for(int i = 0; i < s1.length; i++) {
			String rev = "";
			for(int j = s1[i].length()-1; j >= 0; j--) {
				rev += s1[i].charAt(j);
			}
			if(s1[i].equals(rev)) {
				count++;
			}
		}

		System.out.println("Count: " + count);

	}

}
