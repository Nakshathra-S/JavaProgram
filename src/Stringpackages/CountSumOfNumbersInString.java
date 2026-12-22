package Stringpackages;

public class CountSumOfNumbersInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "abc12def23gh4";
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                sum += ch - '0';
            }
        }

        System.out.println(sum);

	}

}
