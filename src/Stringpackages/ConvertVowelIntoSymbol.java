package Stringpackages;

public class ConvertVowelIntoSymbol {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="hello";
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch == 'a' || ch== 'e' || ch=='i' || ch=='o' || ch=='u' || ch == 'A' || ch== 'E' || ch=='I' || ch=='O' || ch=='U') {
				System.out.print("#");
			}
			else {
				System.out.print(ch);
			}
		}
		
		
		
		String result=s.replaceAll("[AEIOUaeiou]", "#");
		System.out.println(result);
		

	}

}
