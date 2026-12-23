package Stringpackages;

public class RemoveBracketsFromExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s = "{[(a+b)*(c-d)]}";

        s = s.replaceAll("[(){}\\[\\]]", "");   // [] = \\[\\]

        System.out.println(s);
    }


}


