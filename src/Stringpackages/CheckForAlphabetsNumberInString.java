package Stringpackages;

public class CheckForAlphabetsNumberInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "Hello 123, I have 45 books and 2026 rupees";

        

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                System.out.print("Numbers");
            } else {
                System.out.print("Alphabets");
            }
        }


	}

}
