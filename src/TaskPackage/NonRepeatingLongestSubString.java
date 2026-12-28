package TaskPackage;

public class NonRepeatingLongestSubString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "abcabcbb";
		String longest = "";
		
		for(int i=0; i<s.length(); i++) {
		    String temp = "";
		    for(int j=i; j<s.length(); j++) {
		        char ch = s.charAt(j);
		        if(temp.contains(ch+"")) {
		            break;
		        }
		        temp = temp + ch;

		        if(temp.length() > longest.length()) {
		            longest = temp;
		        }
		    }
		}
		System.out.println("Longest substring: " + longest);
		System.out.println("Length: " + longest.length());
	}

}
