package Stringpackages;

public class CountStringNumbersSymbols {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="hello@123";
		
		int count1=0;
		int count2=0;
		int count3=0;
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isLetter(ch)) {
				count1++;
			}
			else if(Character.isDigit(ch)) {
				count2++;
			}
			else {
				count3++;
			}
		}
		
		System.out.println("Alphabets: " + count1);
		System.out.println("Numbers: " + count2);
		System.out.println("Special Symbols: " + count3);

	}

}
