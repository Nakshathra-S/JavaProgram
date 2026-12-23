package Stringpackages;

public class ToggleString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="HelLo WorLD @123";
		String s1="";
		for(int i=0;i<s.length(); i++) {
			char ch = s.charAt(i);
			
			if(Character.isLowerCase(ch)) {
				s1 += Character.toUpperCase(ch);
			}
			else if(Character.isUpperCase(ch)){
				s1 += Character.toLowerCase(ch);
			}
			else {
				s1 +=ch;
			}	
		}
		System.out.println(s1);

	}

}
